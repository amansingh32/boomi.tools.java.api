package boomi.tools.java.api;

import boomi.tools.java.dao.StoredProcedureDaoA;
import boomi.tools.java.dto.ProcedureRequestDTOA;
import boomi.tools.java.dto.ProcedureResponseDTOA;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/procedure")
@Tag(name = "Stored Procedure A", description = "APIs for executing alternate stored procedures and retrieving process logs")
public class StoredProcedureControllerA {

    @Autowired
    private StoredProcedureDaoA storedProcedureDaoA;

    @PostMapping("/get-process-log")
    @Operation(summary = "Get process logs", description = "Executes a stored procedure and returns a list of process logs based on the provided request")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Process logs retrieved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request payload"),
            @ApiResponse(responseCode = "500", description = "Internal server error during procedure execution")
    })
    public ResponseEntity<List<ProcedureResponseDTOA>> getProcessLog(@RequestBody ProcedureRequestDTOA request) {
        List<ProcedureResponseDTOA> logs = storedProcedureDaoA.getProcessLog(request);
        return ResponseEntity.ok(logs);
    }


}
