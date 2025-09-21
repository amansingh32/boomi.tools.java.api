package boomi.tools.java.dao;

import boomi.tools.java.dto.BacklogResponse;
import boomi.tools.java.dto.ProcedureResponseDTO;

import java.util.List;

public interface StoredProcedureDao {
    ProcedureResponseDTO executeAndFetchResultSet(String dbIdentifier,String procName, int resultSetIndex);

    List<BacklogResponse> executeAndFetchBacklogResult(String databaseIdentifier ,String procName);
}
