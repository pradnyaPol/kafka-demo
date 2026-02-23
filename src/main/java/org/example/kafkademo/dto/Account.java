package org.example.kafkademo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Account {
    @JsonProperty("accountNumber")
    private Integer accountId;

    @JsonProperty("accountBalance")
    private Double amount;
}
