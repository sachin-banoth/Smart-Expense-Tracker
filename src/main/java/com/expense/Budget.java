package com.expense;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
public class Budget {
 @Id public String month;
 @Column(precision=14,scale=2,nullable=false)
 public BigDecimal amount;
}