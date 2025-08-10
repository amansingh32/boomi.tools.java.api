package boomi.tools.java.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Represents the count of inbound logs for a specific source or category")
public class InboundLogCount {

    @Schema(description = "Name of the source or category", example = "BoomiProcess1")
    private String name;

    @Schema(description = "Number of inbound logs", example = "42")
    private int count;

    public InboundLogCount(String name, int count) {
        this.name = name;
        this.count = count;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }
}
