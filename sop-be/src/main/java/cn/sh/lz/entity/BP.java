package cn.sh.lz.entity;

import cn.sh.lz.validation.DbpLessThanSbp;
import cn.sh.lz.validation.HasBloodPressure;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.GenerationTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import java.time.OffsetDateTime;
import java.util.UUID;

@DbpLessThanSbp
@Entity
@Getter
@NoArgsConstructor
@Setter
@Table(name = "bp")
public class BP implements HasBloodPressure {
    // jpa generate
    @Id
    private UUID id;

    @Max(299)
    @Min(1)
    private Short sbp;

    @Max(299)
    @Min(1)
    private Short dbp;

    @Max(180)
    @Min(40)
    private Short hr;

    // db generate
    @Column(insertable = false, name = "measured_at", updatable = false)
    @Generated(GenerationTime.INSERT)
    @Setter(AccessLevel.NONE)
    private OffsetDateTime measuredAt;
}
