package boomi.tools.java.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request payload for executing a stored procedure")
public class ProcedureRequestDTO {

    @Schema(
            description = "Identifier of the database where the stored procedure should be executed",
            example = "prod_db_01",
            required = true
    )
    private String databaseIdentifier;

    @Schema(
            description = "Index of the result set to retrieve from the stored procedure",
            example = "0",
            required = true
    )

    private int resultSetIndex;
    private String procName;

    public String getProcedureName() {
        return procName;
    }
    public void setProcedureName(String procName) {
        this.procName = procName;
    }

    public ProcedureRequestDTO() {}

    public ProcedureRequestDTO(String databaseIdentifier, int resultSetIndex) {
        this.databaseIdentifier = databaseIdentifier;
        this.resultSetIndex = resultSetIndex;
    }

    public String getDatabaseIdentifier() {
        return databaseIdentifier;
    }

    public void setDatabaseIdentifier(String databaseIdentifier) {
        this.databaseIdentifier = databaseIdentifier;
    }

    public int getResultSetIndex() {
        return resultSetIndex;
    }

    public void setResultSetIndex(int resultSetIndex) {
        this.resultSetIndex = resultSetIndex;
    }
}