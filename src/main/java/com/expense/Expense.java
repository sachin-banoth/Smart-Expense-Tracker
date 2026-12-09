package com.expense;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity
public class Expense {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 public Long id;
 public String category;
 @Column(precision=14,scale=2,nullable=false)
 public BigDecimal amount;
 public LocalDate date;
}