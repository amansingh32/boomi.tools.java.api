package boomi.tools.java.api;

import boomi.tools.java.dto.InboundLogCount;
import boomi.tools.java.service.InboundLogCountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/log-count")
@Tag(name = "Inbound Log Count", description = "APIs for retrieving inbound log counts different databases")
public class InboundLogCountController {

    private final InboundLogCountService inboundLogCountService;

    public InboundLogCountController(InboundLogCountService inboundLogCountService) {
        this.inboundLogCountService = inboundLogCountService;
    }

    @GetMapping
    @Operation(
            summary = "Fetch inbound log count",
            description = "Retrieves the count of inbound logs from the specified database"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved log counts"),
            @ApiResponse(responseCode = "400", description = "Invalid database parameter"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public List<InboundLogCount> fetchLogCount(
            @Parameter(description = "Name of the database to fetch log counts from", required = true)
            @RequestParam String db,
            @RequestParam String procName
    ) {
        return inboundLogCountService.getLogCount(db, procName);
    }
}
