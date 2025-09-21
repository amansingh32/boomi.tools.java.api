package boomi.tools.java.api;

import boomi.tools.java.dto.Backlog2011MesResponse;
import boomi.tools.java.service.Backlog2011MesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/backlog-2011-mes")
@Tag(name = "Backlog 2011 MES", description = "Persisted data for Backlog 2011 MES")
public class Backlog2011MesController {

    @Autowired
    private Backlog2011MesService service;

    @GetMapping
    @Operation(summary = "Fetch Backlog 2011 MES Data using stored procedure")
    public List<Backlog2011MesResponse> getBacklogData(
            @RequestParam String dbIdentifier,
            @RequestParam String procName,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime endDate,
            @RequestParam(required = false) Long Id
    ) {
        LocalDateTime localStart = startDate != null ? startDate.atZoneSameInstant(ZoneId.of("Asia/Kolkata")).toLocalDateTime() : null;
        LocalDateTime localEnd = endDate != null ? endDate.atZoneSameInstant(ZoneId.of("Asia/Kolkata")).toLocalDateTime() : null;

        return service.getBacklogData(localStart, localEnd, dbIdentifier, Id, procName);
    }
}
