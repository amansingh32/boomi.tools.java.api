package boomi.tools.java.service;

import boomi.tools.java.dao.Backlog2011MesDao;
import boomi.tools.java.dto.Backlog2011MesResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class Backlog2011MesService {

    @Autowired
    private Backlog2011MesDao dao;

    public List<Backlog2011MesResponse> getBacklogData(LocalDateTime startDate, LocalDateTime endDate, String dbIdentifier, Long Id , String procName) {
        return dao.fetchBacklogData(startDate, endDate, dbIdentifier, Id, procName);
    }
}
