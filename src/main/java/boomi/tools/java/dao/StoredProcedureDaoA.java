package boomi.tools.java.dao;


import boomi.tools.java.dto.ProcedureRequestDTOA;
import boomi.tools.java.dto.ProcedureResponseDTOA;
import java.util.List;

public interface StoredProcedureDaoA {
    List<ProcedureResponseDTOA> getProcessLog(ProcedureRequestDTOA request);
}
