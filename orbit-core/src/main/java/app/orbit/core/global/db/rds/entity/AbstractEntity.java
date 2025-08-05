package app.orbit.core.global.db.rds.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;

@Getter
@MappedSuperclass
@EntityListeners(value = {AuditingEntityListener.class})
public abstract class AbstractEntity {

    /**
     * 생성 날짜/시간
     */
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createDateTime;

    /**
     * 수정 날짜/시간
     */
    @LastModifiedDate
    @Column(nullable = false, updatable = true)
    private LocalDateTime updateDateTime;
}