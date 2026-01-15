package com.settlehub.debtservice.entities;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class AuditedEntities {

    @CreatedBy
    @Column(updatable = false , name="created_by")
    protected String createdBy = "system";

    @CreatedDate
    @Column(updatable = false , name = "created_date")
    @CreationTimestamp
    protected LocalDateTime createdDate;

    @LastModifiedBy
    @Column(name = "updated_date")
    @UpdateTimestamp
    protected LocalDateTime updatedDate;

    @LastModifiedDate
    @Column(name="updated_by")
    protected String updatedBy = "system";

    @Column(name = "is_deleted", columnDefinition = "TINYINT(1)")
    protected  Boolean isDeleted = false;

    // Getters and setters (or use Lombok @Getter/@Setter if preferred)
}
