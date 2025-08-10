package boomi.tools.java.util;

import boomi.tools.java.dto.BacklogResponse;
import boomi.tools.java.dto.ProcedureResponseDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbUtil {

    public static Connection getConnection(String url, String username, String password) throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    public static ProcedureResponseDTO extractResultSet(ResultSet rs) throws SQLException {
        ResultSetMetaData meta = rs.getMetaData();
        int columnCount = meta.getColumnCount();

        List<String> columns = new ArrayList<>();
        for (int i = 1; i <= columnCount; i++) {
            columns.add(meta.getColumnLabel(i));
        }

        List<List<Object>> rows = new ArrayList<>();
        while (rs.next()) {
            List<Object> row = new ArrayList<>();
            for (int i = 1; i <= columnCount; i++) {
                row.add(rs.getObject(i));
            }
            rows.add(row);
        }

        return new ProcedureResponseDTO(columns, rows);
    }

    public static List<BacklogResponse> mapBacklogResultSet(ResultSet rs) throws SQLException {
        List<BacklogResponse> responses = new ArrayList<>();
        int col1 = 1, col2 = 2, col3 = 3;

        while (rs.next()) {
            BacklogResponse dto = new BacklogResponse(
                    rs.getInt(col1),
                    rs.getString(col2),
                    rs.getInt(col3)
            );
            responses.add(dto);
        }
        return responses;
    }

}
