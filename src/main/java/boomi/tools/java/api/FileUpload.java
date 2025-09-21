package boomi.tools.java.api;

import boomi.tools.java.dao.FileRequest;
import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class FileUpload {
    private final String UPLOAD_DIR = "C:/Uploaded-files"; // Configure your network path here

    @PostMapping("/create-folder")
    public String createFolder(@RequestParam("folder_name") String folderName) {
        String folderPath = UPLOAD_DIR + "/" + folderName;

        File folder = new File(folderPath);
        if (!folder.exists()) {
            boolean created = folder.mkdirs();
            if (created) {
                return "Folder created: " + folderName;
            } else {
                return "Failed to create folder";
            }
        } else {
            return "Folder already exists: " + folderName;
        }
    }
    @GetMapping("/list-folders")
    public ResponseEntity<List<String>> listFolders() {
        File rootDir = new File(UPLOAD_DIR);
        File[] folders = rootDir.listFiles(File::isDirectory);
        List<String> folderNames = new ArrayList<>();

        if (folders != null) {
            for (File folder : folders) {
                folderNames.add(folder.getName());
            }
        }
        return ResponseEntity.ok(folderNames);
    }
    @PostMapping("/files/getfilesforPreview/")
    public ResponseEntity<Resource> getFile(@RequestBody FileRequest request) throws IOException {
        String folder = URLDecoder.decode(request.getFolder(), StandardCharsets.UTF_8);
        String fileName = URLDecoder.decode(request.getFileName(), StandardCharsets.UTF_8);

        Path filePath = Paths.get(UPLOAD_DIR)
                .resolve(folder)
                .resolve(fileName)
                .normalize();

        if (!Files.exists(filePath)) {
            return ResponseEntity.notFound().build();
        }
        Resource resource = new UrlResource(filePath.toUri());

        String contentType = Files.probeContentType(filePath);
        System.out.println("contentType: " + contentType);
        if (contentType == null) {
            // fallback based on extension
            if (fileName.endsWith(".xlsx")) {
                contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            } else if (fileName.endsWith(".xls")) {
                contentType = "application/vnd.ms-excel";
            } else if (fileName.endsWith(".pdf")) {
                contentType = "application/pdf";
            } else {
                contentType = "application/octet-stream";
            }
        }
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileName + "\"")
                .body(resource);

    }
    @GetMapping("/files/{folderName}")
    public ResponseEntity<List<Map<String, Object>>> listFilesByFolder(@PathVariable String folderName) throws IOException {
        String folderPath = UPLOAD_DIR + "/" + folderName;
        File folder = new File(folderPath);
        File[] files = folder.listFiles();
        List<Map<String, Object>> fileList = new ArrayList<>();

        if (files != null) {
            for (File file : files) {
                Map<String, Object> fileData = new HashMap<>();
                fileData.put("FileName", file.getName());
                fileData.put("fileSize", file.length());
                fileData.put("fileType", Files.probeContentType(file.toPath()));
                fileList.add(fileData);
            }
        }
        return ResponseEntity.ok(fileList);
    }
    @PostMapping("/upload")
    public String uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("folder_name") String folderName) {

        String UPLOAD_DIR = "C:/Uploaded-files/" + folderName;

        try {

            File uploadDirectory = new File(UPLOAD_DIR);
            if (!uploadDirectory.exists()) {
                boolean created = uploadDirectory.mkdirs();
                System.out.println("Created upload directory: " + created);
            }

            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null || originalFilename.isEmpty()) {
                throw new IllegalArgumentException("Invalid file name!");
            }

            String filePath = UPLOAD_DIR + File.separator + originalFilename;
            File targetFile = new File(filePath);

            // Save file
            FileUtils.copyInputStreamToFile(file.getInputStream(), targetFile);

            System.out.println("✅ File saved at: " + targetFile.getAbsolutePath());

            return "File uploaded and processed successfully: " + originalFilename;
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return "Failed to process file: " + e.getMessage();
        } catch (IOException e) {
            e.printStackTrace();
            return "Failed to upload or save file: " + e.getMessage();
        } catch (Exception e) {
            e.printStackTrace();
            return "An unexpected error occurred: " + e.getMessage();
        }
    }
    private void processExcelFile(MultipartFile file) throws IOException {
        System.out.println("Processing file: " + file.getOriginalFilename());
        System.out.println("File size: " + file.getSize() + " bytes");

        if (file.getSize() == 0) {
            throw new IllegalArgumentException("Uploaded file is empty!");
        }

        try (InputStream inputStream = file.getInputStream()) {
            try {
                Workbook workbook = WorkbookFactory.create(inputStream);
                System.out.println("Excel detected. Processing workbook...");

                Sheet sheet = workbook.getSheetAt(0);
                for (Row row : sheet) {
                    for (Cell cell : row) {
                        System.out.print(getCellValue(cell) + "\t");
                    }
                    System.out.println();
                }

            } catch (Exception ex) {
                System.out.println("Not a valid Excel file. Trying CSV...");
                processCsvFile(file); // implement CSV parsing
            }
        }
    }
    private void processCsvFile(MultipartFile file) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
    private String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        DataFormatter dataFormatter = new DataFormatter();
        return dataFormatter.formatCellValue(cell);
    }
    @GetMapping("/files")
    public ResponseEntity<List<Map<String, Object>>> listFiles() throws IOException {
        File folder = new File(UPLOAD_DIR);
        File[] files = folder.listFiles();
        List<Map<String, Object>> fileList = new ArrayList<>();

        if (files != null) {
            for (File file : files) {
                Map<String, Object> fileData = new HashMap<>();
                fileData.put("FileName", file.getName());
                fileData.put("fileSize", file.length());
                fileData.put("fileType", Files.probeContentType(file.toPath()));
                fileList.add(fileData);
            }
        }
        return ResponseEntity.ok(fileList);
    }
}
