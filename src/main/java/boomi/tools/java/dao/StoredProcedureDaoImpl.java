package boomi.tools.java.dao;

import boomi.tools.java.datasource.DatabaseConfigService;
import boomi.tools.java.dto.BacklogResponse;
import boomi.tools.java.dto.ProcedureResponseDTO;
import boomi.tools.java.util.DbUtil;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;

@Repository
public class StoredProcedureDaoImpl implements StoredProcedureDao {

    private final DatabaseConfigService configService;

    public StoredProcedureDaoImpl(DatabaseConfigService configService) {
        this.configService = configService;
    }

    @Override
    public ProcedureResponseDTO executeAndFetchResultSet(String dbIdentifier,  String procName ,int resultSetIndex) {
        String url = configService.getUrl(dbIdentifier);
        String username = configService.getUsername(dbIdentifier);
        String password = configService.getPassword(dbIdentifier);


        String sql = "{call " + procName + "}";

        try (Connection conn = DbUtil.getConnection(url, username, password);
             CallableStatement stmt = conn.prepareCall(sql)) {

            boolean hasResults = stmt.execute();
            int currentIndex = 0;

            while (hasResults) {
                if (currentIndex == resultSetIndex) {
                    try (ResultSet rs = stmt.getResultSet()) {
                        return DbUtil.extractResultSet(rs);
                    }
                }
                hasResults = stmt.getMoreResults();
                currentIndex++;
            }

            throw new RuntimeException("Result set index out of bounds");
        } catch (SQLException e) {
            throw new RuntimeException("Error executing stored procedure", e);
        }
    }

    @Override
    public List<BacklogResponse> executeAndFetchBacklogResult(String dbIdentifier, String procName) {
        String url = configService.getUrl(dbIdentifier);
        String username = configService.getUsername(dbIdentifier);
        String password = configService.getPassword(dbIdentifier);

        String sql = "{call " + procName + "}";
        try (
                Connection conn = DbUtil.getConnection(url, username, password);
                CallableStatement stmt = conn.prepareCall(sql);
                ResultSet rs = stmt.executeQuery()
        ) {
            return DbUtil.mapBacklogResultSet(rs);
        } catch (SQLException e) {
            throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
        }
    }
}



//            boolean hasResults = stmt.execute();
//
//            List<Integer> actualRowCounts = new ArrayList<>();
//            List<BacklogResponse> backlogSummary = null;
//            int resultSetIndex = 0;
//
//            while (hasResults) {
//                try (ResultSet rs = stmt.getResultSet()) {
//                    ResultSetMetaData metaData = rs.getMetaData();
//                    int columnCount = metaData.getColumnCount();
//
//                    boolean isBacklogSummary = false;
//                    for (int i = 1; i <= columnCount; i++) {
//                        String columnName = metaData.getColumnLabel(i);
//                        if ("S.No.".equalsIgnoreCase(columnName) || "Procedure_Name".equalsIgnoreCase(columnName)) {
//                            isBacklogSummary = true;
//                            break;
//                        }
//                    }
//
//                    if (isBacklogSummary) {
//                        backlogSummary = DbUtil.mapBacklogResultSet(rs);
//                    } else {
//                        int rowCount = 0;
//                        while (rs.next()) {
//                            rowCount++;
//                        }
//                        actualRowCounts.add(rowCount);
//                    }
//                    resultSetIndex++;
//                }
//
//                hasResults = stmt.getMoreResults();
//            }
//
//            if (backlogSummary != null) {
//                for (int i = 0; i < backlogSummary.size() && i < actualRowCounts.size(); i++) {
//                    backlogSummary.get(i).setRowCount(actualRowCounts.get(i));
//                }
//                return backlogSummary;
//            }
//
//            throw new RuntimeException("No summary result set found in stored procedure.");
//        } catch (SQLException e) {
//            throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);

