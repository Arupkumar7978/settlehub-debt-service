package com.settlehub.debtservice.entities;


import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@SQLRestriction("is_deleted = 0")
@SQLDelete(sql = "UPDATE User SET is_deleted = 1 WHERE pkUserId = ?")
public class User extends AuditedEntities{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pkUserId;

    private String name;

    private String email;

    private String userName;

    private String passwordHash;
}
