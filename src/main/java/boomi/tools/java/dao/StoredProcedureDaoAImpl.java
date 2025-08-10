package boomi.tools.java.dao;

import boomi.tools.java.dto.ProcedureRequestDTOA;
import boomi.tools.java.dto.ProcedureResponseDTOA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Map;
@Repository
public class StoredProcedureDaoAImpl implements  StoredProcedureDaoA {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<ProcedureResponseDTOA> getProcessLog(ProcedureRequestDTOA request) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("USP_ProcessLog_Get")
                .returningResultSet("result",
                        BeanPropertyRowMapper.newInstance(ProcedureResponseDTOA.class));

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("Site", request.getSite())
                .addValue("StartDate", request.getStartDate())
                .addValue("EndDate", request.getEndDate())
                .addValue("App", request.getApp());

        Map<String, Object> result = jdbcCall.execute(params);
        return (List<ProcedureResponseDTOA>) result.get("result");
    }
}
