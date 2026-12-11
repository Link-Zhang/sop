package cn.sh.lz.dto;

import cn.sh.lz.entity.BP;
import cn.sh.lz.validation.DbpLessThanSbp;
import cn.sh.lz.validation.HasBloodPressure;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@DbpLessThanSbp
@Getter
@NoArgsConstructor
@Setter
public class BPCreate implements HasBloodPressure {
    @Max(299)
    @Min(1)
    @NotNull
    @Schema(description = "Systolic Blood Pressure", example = "100", requiredMode = Schema.RequiredMode.REQUIRED)
    private Short sbp;

    @Max(299)
    @Min(1)
    @NotNull
    @Schema(description = "Diastolic Blood Pressure(dbp must less than sbp)", example = "80", requiredMode = Schema.RequiredMode.REQUIRED)
    private Short dbp;

    @Max(180)
    @Min(40)
    @NotNull
    @Schema(description = "Heart Rate", example = "60", requiredMode = Schema.RequiredMode.REQUIRED)
    private Short hr;

    public BP toEntity() {
        BP bp = new BP();
        bp.setSbp(sbp);
        bp.setDbp(dbp);
        bp.setHr(hr);
        return bp;
    }
}
