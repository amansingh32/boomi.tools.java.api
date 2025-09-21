package boomi.tools.java.api;

import boomi.tools.java.dto.BacklogResponse;
import boomi.tools.java.dto.ProcedureRequestDTO;
import boomi.tools.java.dto.ProcedureResponseDTO;
import boomi.tools.java.service.StoredProcedureService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sp")
@Tag(name = "Stored Procedure", description = "APIs for executing stored procedures and retrieving backlog data")
public class StoredProcedureController {
    private final StoredProcedureService spService;
    public StoredProcedureController(StoredProcedureService spService) {
        this.spService = spService;
    }
    @PostMapping("/execute")
    @Operation(summary = "Execute a stored procedure",  description = "Executes a stored procedure based on the provided database identifier and result set index")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Procedure executed successfully"), @ApiResponse(responseCode = "400", description = "Invalid input data"), @ApiResponse(responseCode = "500", description = "Internal server error during procedure execution")})
    public ResponseEntity<ProcedureResponseDTO> executeProcedure(@RequestBody ProcedureRequestDTO request) {

        ProcedureResponseDTO response = spService.executeStoredProcedure(request.getDatabaseIdentifier(),  request.getProcedureName(), request.getResultSetIndex());
        return ResponseEntity.ok(response);
    }

//    @PostMapping("/backlog")
//    public List<BacklogResponse> fetchBacklog(@RequestBody ProcedureRequestDTO request) {
//        List<BacklogResponse> response = spService.executeBacklogProcedure(request.getDatabaseIdentifier(), request.getResultSetIndex());
//        return response;
//    }

    @GetMapping("/backlog")
    @Operation(
            summary = "Fetch backlog data",
            description = "Retrieves backlog data by executing a stored procedure for the specified database"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Backlog data retrieved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid database identifier"),
            @ApiResponse(responseCode = "500", description = "Internal server error during backlog retrieval")
    })
    public ResponseEntity<List<BacklogResponse>> getBacklog(
            @Parameter(description = "Identifier of the database to fetch backlog from", required = true)
            @RequestParam String databaseIdentifier,
          @Parameter(description = "Name of the stored procedure to execute", required = true)
          @RequestParam String procName
    ) {
        List<BacklogResponse> response = spService.executeBacklogProcedure(databaseIdentifier,procName);
        return ResponseEntity.ok(response);
    }
}
