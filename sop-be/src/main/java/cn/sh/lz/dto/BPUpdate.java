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

@DbpLessThanSbp
@Getter
@NoArgsConstructor
@Setter
public class BPUpdate implements HasBloodPressure {
    @Max(180)
    @Min(40)
    @Schema(description = "Systolic Blood Pressure", example = "100")
    private Short sbp;

    @Max(180)
    @Min(40)
    @Schema(description = "Diastolic Blood Pressure(dbp must less than sbp)", example = "80")
    private Short dbp;

    @Max(180)
    @Min(40)
    @Schema(description = "Heart Rate", example = "60")
    private Short hr;

    public void applyTo(BP bp) {
        if (sbp != null) {
            bp.setSbp(sbp);
        }
        if (dbp != null) {
            bp.setDbp(dbp);
        }
        if (hr != null) {
            bp.setHr(hr);
        }
    }
}
