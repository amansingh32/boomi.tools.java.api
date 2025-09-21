package boomi.tools.java.service;

import boomi.tools.java.dao.InboundLogCountDao;
import boomi.tools.java.dto.InboundLogCount;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InboundLogCountService {

    private final InboundLogCountDao inboundLogCountDao;

    public InboundLogCountService(InboundLogCountDao inboundLogCountDao) {
        this.inboundLogCountDao = inboundLogCountDao;
    }

    public List<InboundLogCount> getLogCount(String dbIdentifier, String procName) {
        return inboundLogCountDao.fetchLogCount(dbIdentifier, procName);
    }
}
