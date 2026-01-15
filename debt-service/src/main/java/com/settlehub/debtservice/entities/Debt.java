package com.settlehub.debtservice.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@SQLRestriction("is_deleted = 0")
@SQLDelete(sql = "UPDATE Debts SET isDeleted = 1 WHERE pkDebtId = ?")
public class Debt extends AuditedEntities{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pkDebtId;

    private BigDecimal amountOwed;

//    The user who owes money
    @ManyToOne
    @JoinColumn(name = "fk_owed_by_user")
    private User owedBy;

//    The user ho owed money ( payer )
    @ManyToOne
    @JoinColumn(name = "fk_owed_to_user")
    private User owedTo;

    @Column(name="fk_transaction_id")
    private Long fkTransactionId;

    @Column(columnDefinition = "TINYINT(1)")
    private Boolean isSettled = false;
}
