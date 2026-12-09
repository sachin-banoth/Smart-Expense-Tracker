package com.expense;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity
public class Expense {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String category;
 @Column(nullable=false,precision=15,scale=2) public BigDecimal amount;
 @Column(nullable=false) public LocalDate date;
}