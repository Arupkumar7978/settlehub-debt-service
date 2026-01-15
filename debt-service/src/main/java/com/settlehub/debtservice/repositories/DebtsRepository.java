package com.settlehub.debtservice.repositories;

import com.settlehub.debtservice.entities.Debt;
import org.springframework.stereotype.Repository;

@Repository
public class DebtsRepository extends AbstractRepository<Debt, Long>{
    public DebtsRepository(){
        super(Debt.class);
    }
}
