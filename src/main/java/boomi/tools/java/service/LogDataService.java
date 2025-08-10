
/*

http://localhost:8181/api/logtable/tabledata
http://localhost:8181/api/logtable/tableName
method get
 */

package boomi.tools.java.service;

import boomi.tools.java.datasource.DatabaseConfigService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.boot.jdbc.DataSourceBuilder;

import javax.sql.DataSource;
import java.util.Map;
import java.util.*;

@Service
public class LogDataService {

    private final DatabaseConfigService configService;
    public LogDataService(DatabaseConfigService configService)
    {
        this.configService = configService;
    }
///  use Enum instead of string dbIdentifier
    private JdbcTemplate getJdbcTemplate(String dbIdentifier)
    {
        String url = configService.getUrl(dbIdentifier);
        String username = configService.getUsername(dbIdentifier);
        String password = configService.getPassword(dbIdentifier);

        DataSource dataSource = DataSourceBuilder.create()
                .url(url)
                .username(username)
                .password(password)
                .build();

        return new JdbcTemplate(dataSource);
    }

    public List<String> getAllTables(String dbIdentifier) {
        String query = "SELECT TABLE_NAME FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_TYPE='BASE TABLE'";
        List<String> Lst_All_DBTables_Name = getJdbcTemplate(dbIdentifier).queryForList(query, String.class);
          /*
        List<Map<String, Object>> rows
        rows.get(0).keySet() -- All Columns
        rows.get(0)			-- First Object
        rows.get(0).get("Boomi_tran_id") -- value of the column
          */

        return Lst_All_DBTables_Name;
    }

    /**
     * execute input sql  query.
     */
    public List<Map<String, Object>> getDataBySqlQuery(String dbIdentifier, String SqlQuery)
    {
       // String query = SqlQuery;
        // "SELECT * FROM " + tableName;
        List<Map<String, Object>> rows=getJdbcTemplate(dbIdentifier).queryForList(SqlQuery);
        /*
        List<Map<String, Object>> rows
        rows.get(0).keySet() -- All Columns
        rows.get(0)			-- First Object
        rows.get(0).get("Boomi_tran_id") -- value of the column
          */
        return rows;
    }
    /**
     * Fetch data from a given table.
     */
    public List<Map<String, Object>> getTableData(String dbIdentifier, String tableName)
    {

        String query = "SELECT * FROM " + tableName;
        List<Map<String, Object>> rows=getJdbcTemplate(dbIdentifier).queryForList(query);
        /*
        List<Map<String, Object>> rows
        rows.get(0).keySet() -- All Columns
        rows.get(0)			-- First Object
        rows.get(0).get("Boomi_tran_id") -- value of the column
          */
        return rows;
    }

    public List<String> getTableColumnNames(String dbIdentifier, String tableName)
    {
        String query = "SELECT TOP 1 * FROM " + tableName;
        List<Map<String, Object>> rows = getJdbcTemplate(dbIdentifier).queryForList(query);

        if (!rows.isEmpty()) {
            return new ArrayList<>(rows.get(0).keySet());
        } else {
            return Collections.emptyList();
        }
    }

}
