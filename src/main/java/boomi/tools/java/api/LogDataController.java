
/*

http://localhost:8181/api/logtable/tabledata?db=ASIA_Log&tableName=Boomi_2011_Log_Get_Scrap_Backflash_SM1
http://localhost:8181/api/logtable/tableName?db=ASIA_Log&tableName=Boomi_2011_Log_Get_Scrap_Backflash_SM1
method get
 */

package boomi.tools.java.api;

import boomi.tools.java.service.LogDataService;

import boomi.tools.java.dto.LogDataRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;


@RestController
@RequestMapping("/api/logtable")
@Tag(name = "Log Data", description ="APIs for retrieving database and table infromation from log sources")


public class LogDataController {

    @Autowired
    private LogDataService logQueryService;

    // 1.Get all table names
    @PostMapping("/tableName")
    // swagger related: begin
    @Operation(
            summary = "Get all table names in a database",
            description = "Retrieves a list of all table names from the specified database."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved table names",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Invalid database name provided"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    // swagger related: end

    public ResponseEntity<List<String>> getAllTables(@RequestBody LogDataRequest request)
    {
        ResponseEntity<List<String>> lst_table_name=ResponseEntity.ok(logQueryService.getAllTables(request.getDb()));
        return lst_table_name;
    }

    //2. Get data from specific table
    @PostMapping("/getDataBySqlQuery")
    public ResponseEntity<List<Map<String, Object>>> getDataBySqlQuery(@RequestBody LogDataRequest request) {
        ResponseEntity<List<Map<String, Object>>> lst_table_rows= ResponseEntity.ok(logQueryService.getDataBySqlQuery(request.getDb(), request.getSqlQuery()));
        return lst_table_rows;
    }
    //2. Get data from specific table
    @PostMapping("/tabledata")

    @Operation(
            summary = "Get all column names from a table",
            description = "Retrieves a list of all column names for the specified table."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved column names",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Invalid database or table name provided"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Map<String, Object>>> getTableData(@RequestBody LogDataRequest request) {
        ResponseEntity<List<Map<String, Object>>> lst_table_rows= ResponseEntity.ok(logQueryService.getTableData(request.getDb(), request.gettableName()));
        return lst_table_rows;
    }

    @PostMapping("/columns")

    @Operation(
            summary = "Get all column names from a table",
            description = "Retrieves a list of all column names for the specified table."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved column names",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Invalid database or table name provided"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<String>> getTableColumns(@RequestBody LogDataRequest request) {
        ResponseEntity<List<String>> columns =ResponseEntity.ok(logQueryService.getTableColumnNames(request.getDb(), request.gettableName()));
        return columns;
    }
}

