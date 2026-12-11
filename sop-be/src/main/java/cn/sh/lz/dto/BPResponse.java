package cn.sh.lz.dto;

import cn.sh.lz.entity.BP;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@AllArgsConstructor
@Builder
@Getter
@NoArgsConstructor
public class BPResponse {
    @Schema(description = "BP ID(UUID v7)", example = "01a20ce8-1d51-7317-b0f7-a32b3cb193ed", requiredMode = Schema.RequiredMode.REQUIRED)
    private UUID id;

    @Schema(description = "Systolic Blood Pressure(1-299)", example = "100", requiredMode = Schema.RequiredMode.REQUIRED)
    private Short sbp;

    @Schema(description = "Diastolic Blood Pressure(1-299, dbp must less than sbp)", example = "80", requiredMode = Schema.RequiredMode.REQUIRED)
    private Short dbp;

    @Schema(description = "Heart Rate(40-180)", example = "60", requiredMode = Schema.RequiredMode.REQUIRED)
    private Short hr;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", timezone = "UTC")
    @Schema(description = "BP Measured At(UTC)", example = "2024-05-04T09:04:05.001Z", requiredMode = Schema.RequiredMode.REQUIRED)
    private OffsetDateTime measuredAt;

    public static BPResponse from(BP bp) {
        return BPResponse.builder().id(bp.getId()).sbp(bp.getSbp()).dbp(bp.getDbp()).hr(bp.getHr()).measuredAt(bp.getMeasuredAt()).build();
    }
}
