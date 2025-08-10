package boomi.tools.java.dto;

import io.swagger.v3.oas.annotations.media.Schema;
@Schema(description = "Request payload for logging data into a specified database and table.")
public class LogDataRequest
{

    public LogDataRequest() {
        // This is necessary for frameworks that deserialize objects.
    }

    //db: begin
    private String db;
    public String getDb()
    {
        return db;
    }
    public void setDb(String db)
    {
        this.db=db;
    }
    //db: end

    //tableName: begin
    private String tableName;
    public String gettableName()
    {
        return tableName;
    }
    public void setTableName(String tableName)
    {
        this.tableName = tableName;
    }

    private  String  sqlQuery;

    public String  getSqlQuery()
    {
        return sqlQuery;
    }

    public void setSqlQuery(String sqlQuery)
    {
        this.sqlQuery = sqlQuery;
    }
    //tableName: begin
    public LogDataRequest(String db , String tableName , String sqlQuery) {
        this.db = db;
        this.tableName = tableName;
        this.sqlQuery = sqlQuery;
    }
}
