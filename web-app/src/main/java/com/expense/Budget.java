package com.expense;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
public class Budget {
 @Id public String month;
 @Column(nullable=false,precision=15,scale=2) public BigDecimal amount;
}