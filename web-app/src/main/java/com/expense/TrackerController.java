package com.expense;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
@RestController
@RequestMapping("/api")
public class TrackerController {
 private final ExpenseRepository expenses;
 private final BudgetRepository budgets;
 public TrackerController(ExpenseRepository expenses,BudgetRepository budgets){this.expenses=expenses;this.budgets=budgets;}
 private YearMonth month(String value){try{return YearMonth.parse(value);}catch(Exception e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid month");}}
 private BigDecimal money(BigDecimal value){if(value==null||value.signum()<=0||value.scale()>2||value.compareTo(new BigDecimal("9999999999999.99"))>0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Enter a positive amount with at most two decimal places");return value;}
 @GetMapping("/summary") public Map<String,Object> summary(@RequestParam String month){
 YearMonth m=month(month); var list=expenses.findByDateBetweenOrderByDateDescIdDesc(m.atDay(1),m.atEndOfMonth());
 BigDecimal total=list.stream().map(e->e.amount).reduce(BigDecimal.ZERO,BigDecimal::add);
 BigDecimal budget=budgets.findById(m.toString()).map(b->b.amount).orElse(BigDecimal.ZERO);
 return Map.of("expenses",list,"budget",budget,"total",total,"remaining",budget.subtract(total));}
 @PostMapping("/expenses") public Expense add(@RequestBody Expense e){
 if(e.category==null||e.category.isBlank()||e.category.length()>100||e.date==null)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Category and date required");
 e.id=null;e.category=e.category.trim();e.amount=money(e.amount);return expenses.save(e);}
 @DeleteMapping("/expenses/{id}") public void delete(@PathVariable Long id){expenses.deleteById(id);}
 @PutMapping("/budget") public Budget budget(@RequestBody Budget b){b.month=month(b.month).toString();b.amount=money(b.amount);return budgets.save(b);}
}