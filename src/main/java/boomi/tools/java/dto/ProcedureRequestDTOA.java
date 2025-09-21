package boomi.tools.java.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request payload for retrieving process logs using stored procedures")
public class ProcedureRequestDTOA {

    @Schema(
            description = "Site identifier for which logs are to be fetched",
            example = "NOIDA",
            required = true
    )
    private String site;

    @Schema(
            description = "Start date for the log retrieval range (format: yyyy-MM-dd)",
            example = "2024-01-01",
            required = true
    )
    private String startDate;

    @Schema(
            description = "End date for the log retrieval range (format: yyyy-MM-dd)",
            example = "2024-01-31",
            required = true
    )
    private String endDate;

    @Schema(
            description = "Application name or identifier",
            example = "BoomiApp",
            required = true
    )
    private String procName;
    private String databaseIdentifier;

    public String getDatabaseIdentifier() {
        return databaseIdentifier;
    }

    public void setDatabaseIdentifier(String databaseIdentifier) {
        this.databaseIdentifier = databaseIdentifier;
    }

    public String getProcName()
    {
        return procName;
    }
    public void setProcName(String procName)
    {
        this.procName = procName;
    }
    private String app;

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public String getSite() {
        return site;
    }

    public void setSite(String site) {
        this.site = site;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}