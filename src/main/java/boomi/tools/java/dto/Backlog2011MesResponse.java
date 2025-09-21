package boomi.tools.java.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public class Backlog2011MesResponse {

    @Schema(description = "Record ID")
    private Long id;

    @Schema(description = "Date/Time of record")
    private LocalDateTime dt;

    @Schema(description = "Name of inbound interface")
    private String name;

    @Schema(description = "Backlog count")
    private Integer count;

    @Schema(description = "Stored procedure used to fetch this record")
    private String procedureName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDt() {
        return dt;
    }

    public void setDt(LocalDateTime dt) {
        this.dt = dt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public String getProcedureName()
    {
        return procedureName;
    }

    public void setProcedureName(String procedureName)
    {
        this.procedureName = procedureName;
    }
}
