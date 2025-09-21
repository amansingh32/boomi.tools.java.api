package boomi.tools.java.service;

import boomi.tools.java.dao.StoredProcedureDao;
import boomi.tools.java.dto.BacklogResponse;
import boomi.tools.java.dto.ProcedureResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StoredProcedureServiceImpl implements StoredProcedureService {

    private final StoredProcedureDao spDao;

    public StoredProcedureServiceImpl(StoredProcedureDao spDao) {
        this.spDao = spDao;
    }

    public ProcedureResponseDTO executeStoredProcedure(String databaseIdentifier, String procName,int resultSetIndex) {
        return spDao.executeAndFetchResultSet(databaseIdentifier,procName, resultSetIndex);
    }

    @Override
    public List<BacklogResponse> executeBacklogProcedure(String databaseIdentifier,String procName) {
        return spDao.executeAndFetchBacklogResult(databaseIdentifier , procName);
    }
}
