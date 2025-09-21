package boomi.tools.java.dao;

import boomi.tools.java.datasource.DatabaseConfigService;
import boomi.tools.java.dto.InboundLogCount;
import boomi.tools.java.util.DbUtil;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class InboundLogCountDao {

    private final DatabaseConfigService configService;

    public InboundLogCountDao(DatabaseConfigService configService) {
        this.configService = configService;
    }

    public List<InboundLogCount> fetchLogCount(String dbIdentifier, String procName) {
        List<InboundLogCount> results = new ArrayList<>();

        String url = configService.getUrl(dbIdentifier);
        String username = configService.getUsername(dbIdentifier);
        String password = configService.getPassword(dbIdentifier);

        try (Connection conn = DbUtil.getConnection(url, username, password);
             CallableStatement stmt = conn.prepareCall("{call " + procName + " }")) {

            boolean hasResults = stmt.execute();

            while (hasResults) {
                try (ResultSet rs = stmt.getResultSet()) {
                    while (rs.next()) {
                        String name = rs.getString("Name");
                        int count = rs.getInt("Count");
                        results.add(new InboundLogCount(name, count));
                    }
                }
                hasResults = stmt.getMoreResults();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException( "Error executing stored procedure", e);
        }

        return results;
    }
}
