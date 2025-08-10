package boomi.tools.java.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Response payload containing the result of a stored procedure execution")
public class ProcedureResponseDTO {

    @Schema(
            description = "List of column names returned by the stored procedure",
            example = "[\"id\", \"name\", \"created_at\"]"
    )
    private List<String> columns;

    @Schema(
            description = "List of rows, where each row is a list of column values",
            example = "[[1, \"John Doe\", \"2023-01-01T00:00:00\"], [2, \"Jane Smith\", \"2023-01-02T00:00:00\"]]"
    )
    private List<List<Object>> rows;

    public ProcedureResponseDTO(List<String> columns, List<List<Object>> rows) {
        this.columns = columns;
        this.rows = rows;
    }

    public List<String> getColumns() {
        return columns;
    }

    public void setColumns(List<String> columns) {
        this.columns = columns;
    }

    public List<List<Object>> getRows() {
        return rows;
    }

    public void setRows(List<List<Object>> rows) {
        this.rows = rows;
    }
}