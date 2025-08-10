package boomi.tools.java.service;

import boomi.tools.java.dto.BacklogResponse;
import boomi.tools.java.dto.ProcedureResponseDTO;

import java.util.List;

public interface StoredProcedureService {
    ProcedureResponseDTO executeStoredProcedure(String databaseIdentifier, int resultSetIndex);

    List<BacklogResponse> executeBacklogProcedure(String databaseIdentifier);
}
