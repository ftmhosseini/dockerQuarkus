package org.acme;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class SumResult extends PanacheEntity {
    public int number1;
    public int number2;
    public int result;

    public SumResult() {}
}
