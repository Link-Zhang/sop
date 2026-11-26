package cn.sh.lz.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.GenerationTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor
@Setter
public class Todo {
    // jpa generate
    @Id
    private UUID id;

    private String content;

    private boolean done;

    // db generate
    @Column(insertable = false, name = "created_at", updatable = false)
    @Generated(GenerationTime.INSERT)
    @Setter(AccessLevel.NONE)
    private OffsetDateTime createdAt;
}
