package boomi.tools.java.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Represents a single backlog entry returned from a stored procedure")
public class BacklogResponse {

    @Schema(description = "Serial number of the backlog entry", example = "1")
    private int serialNumber;

    @Schema(description = "Name of the stored procedure associated with the backlog", example = "sp_get_backlog_data")
    private String procedureName;

    @Schema(description = "Number of rows returned by the stored procedure", example = "150")
    private int rowCount;

    public BacklogResponse() {}

    public BacklogResponse(int serialNumber, String procedureName, int rowCount) {
        this.serialNumber = serialNumber;
        this.procedureName = procedureName;
        this.rowCount = rowCount;
    }

    public int getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getProcedureName() {
        return procedureName;
    }

    public void setProcedureName(String procedureName) {
        this.procedureName = procedureName;
    }

    public int getRowCount() {
        return rowCount;
    }

    public void setRowCount(int rowCount) {
        this.rowCount = rowCount;
    }
}