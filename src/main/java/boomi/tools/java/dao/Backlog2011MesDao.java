package boomi.tools.java.dao;

import boomi.tools.java.datasource.DatabaseConfigService;
import boomi.tools.java.dto.Backlog2011MesResponse;
import boomi.tools.java.util.DbUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class Backlog2011MesDao {

    @Autowired
    private DatabaseConfigService configService;

    public List<Backlog2011MesResponse> fetchBacklogData(LocalDateTime startDate, LocalDateTime endDate, String dbIdentifier, Long id, String procName) {

        String url = configService.getUrl(dbIdentifier);
        String username = configService.getUsername(dbIdentifier);
        String password = configService.getPassword(dbIdentifier);

        List<Backlog2011MesResponse> responseList = new ArrayList<>();

        String sql = "{call " + procName + "(?,?,?)}";

        try (Connection conn = DbUtil.getConnection(url, username, password);
             CallableStatement stmt = conn.prepareCall(sql)) {

            // Set Id
            if (id != null) {
                stmt.setLong(1, id);
            } else {
                stmt.setNull(1, Types.BIGINT);
            }

            // Set startDate
            // Handle null-safe parameter setting
            if (startDate != null) {
                stmt.setTimestamp(2, Timestamp.valueOf(startDate));
            } else {
                stmt.setNull(2, Types.TIMESTAMP);
            }

            // Set endDate
            if (endDate != null) {
                stmt.setTimestamp(3, Timestamp.valueOf(endDate));
            } else {
                stmt.setNull(3, Types.TIMESTAMP);
            }

            boolean hasResult = stmt.execute();

            while (hasResult) {
                try (ResultSet rs = stmt.getResultSet()) {
                    while (rs.next()) {
                        Backlog2011MesResponse res = new Backlog2011MesResponse();
                        res.setId(rs.getLong("Id"));
                        res.setDt(rs.getTimestamp("DateTime_Stamp").toLocalDateTime());
                        res.setName(rs.getString("Name"));
                        res.setCount(rs.getInt("Count"));
                        res.setProcedureName(procName);
                        responseList.add(res);
                    }
                }
                hasResult = stmt.getMoreResults();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error executing stored procedure" +procName, e);
        }
        return responseList;
    }
}
