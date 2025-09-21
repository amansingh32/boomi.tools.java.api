package boomi.tools.java.dao;

import boomi.tools.java.datasource.DatabaseConfigService;

import boomi.tools.java.dto.ProcedureRequestDTOA;
import boomi.tools.java.dto.ProcedureResponseDTOA;
import boomi.tools.java.util.DbUtil;
import java.util.ArrayList;
import org.springframework.stereotype.Repository;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
@Repository
public class StoredProcedureDaoAImpl implements  StoredProcedureDaoA {

    private final DatabaseConfigService configService;

    public StoredProcedureDaoAImpl(DatabaseConfigService configService) {
        this.configService = configService;
    }

    @Override
    public List<ProcedureResponseDTOA> getProcessLog(ProcedureRequestDTOA request) {
        String url = configService.getUrl(request.getDatabaseIdentifier());
        String username = configService.getUsername(request.getDatabaseIdentifier());
        String password = configService.getPassword(request.getDatabaseIdentifier());

        String sql = "{call " + request.getProcName() + "(?, ?, ?, ?)}";
        List<ProcedureResponseDTOA> results = new ArrayList<>();

        try (
                Connection conn = DbUtil.getConnection(url, username, password);
                CallableStatement stmt = conn.prepareCall(sql)
        ) {

            stmt.setString(1, request.getSite());
            stmt.setString(2, request.getStartDate());
            stmt.setString(3, request.getEndDate());
            stmt.setString(4, request.getApp());


            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ProcedureResponseDTOA dto = new ProcedureResponseDTOA();
                    dto.setId(rs.getInt("Id"));
                    dto.setSite(rs.getString("Site"));
                    dto.setName(rs.getString("Name"));
                    dto.setExecutionId(rs.getString("ExecutionId"));
                    dto.setStartTime(rs.getString("StartTime"));
                    dto.setEndTime(rs.getString("EndTime"));
                    dto.setRecord(rs.getLong("Record"));
                    dto.setApp(rs.getString("App"));

                    results.add(dto);
                }
            } catch (SQLException e) {
                throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return results;
    }
}

//    @Override
//    public List<ProcedureResponseDTOA> getProcessLog(ProcedureRequestDTOA request) {
//        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
//                .withProcedureName(request.getProcName())
//                .returningResultSet("result",
//                        BeanPropertyRowMapper.newInstance(ProcedureResponseDTOA.class));
//
//        MapSqlParameterSource params = new MapSqlParameterSource()
//                .addValue("Site", request.getSite())
//                .addValue("StartDate", request.getStartDate())
//                .addValue("EndDate", request.getEndDate())
//                .addValue("App", request.getApp());
//
//        Map<String, Object> result = jdbcCall.execute(params);
//        return (List<ProcedureResponseDTOA>) result.get("result");
//    }

