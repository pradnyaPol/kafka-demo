package org.example.kafkademo.db.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Account {
    @Id
    @Column(name = "account_id")
    private Integer accountId;

    @Column(name = "amount")
    private Double amount;
}
