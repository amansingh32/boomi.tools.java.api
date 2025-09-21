package boomi.tools.java.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response object representing a single process log entry from a stored procedure")
public class ProcedureResponseDTOA {

    @Schema(description = "Unique identifier of the log entry", example = "101")
    private int id;

    @Schema(description = "Site associated with the log entry", example = "NOIDA")
    private String site;

    @Schema(description = "Name of the process or procedure", example = "ProcessDataSync")
    private String name;

    @Schema(description = "Execution ID of the process", example = "exec_20240601_001")
    private String executionId;

    @Schema(description = "Start time of the process execution", example = "2024-06-01T08:00:00")
    private String startTime;

    @Schema(description = "End time of the process execution", example = "2024-06-01T08:15:00")
    private String endTime;

    @Schema(description = "Number of records processed", example = "250")
    private Long record;

    @Schema(description = "Application name associated with the process", example = "BoomiApp")
    private String app;


    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSite() {
        return site;
    }

    public void setSite(String site) {
        this.site = site;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExecutionId() {
        return executionId;
    }

    public void setExecutionId(String executionId) {
        this.executionId = executionId;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public Long getRecord() {
        return record;
    }

    public void setRecord(Long record) {
        this.record = record;
    }
}