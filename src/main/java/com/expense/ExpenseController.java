package com.expense;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.time.*;
import java.math.BigDecimal;
import java.util.*;
@RestController
@RequestMapping("/api")
public class ExpenseController {
 private final ExpenseRepository expenses;
 private final BudgetRepository budgets;
 public ExpenseController(ExpenseRepository expenses,BudgetRepository budgets){this.expenses=expenses;this.budgets=budgets;}
 private void validate(Expense e){
 if(e.category==null||e.category.isBlank()||e.category.length()>100||e.date==null||!valid(e.amount))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid expense");
 }
 private boolean valid(BigDecimal a){return a!=null&&a.signum()>0&&a.scale()<=2&&a.compareTo(new BigDecimal("999999999999.99"))<=0;}
 private YearMonth month(String m){try{return YearMonth.parse(m);}catch(Exception e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid month");}}
 @GetMapping("/expenses") public List<Expense> list(@RequestParam String month){YearMonth m=month(month);return expenses.findByDateBetweenOrderByDateDesc(m.atDay(1),m.atEndOfMonth());}
 @PostMapping("/expenses") public Expense add(@RequestBody Expense e){validate(e);e.id=null;return expenses.save(e);}
 @PutMapping("/expenses/{id}") public Expense edit(@PathVariable Long id,@RequestBody Expense e){validate(e);if(!expenses.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND);e.id=id;return expenses.save(e);}
 @DeleteMapping("/expenses/{id}") public void delete(@PathVariable Long id){if(!expenses.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND);expenses.deleteById(id);}
 @GetMapping("/budget") public BigDecimal budget(@RequestParam String month){return budgets.findById(month(month).toString()).map(b->b.amount).orElse(BigDecimal.ZERO);}
 @PutMapping("/budget") public Budget saveBudget(@RequestBody Budget b){b.month=month(b.month).toString();if(!valid(b.amount))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid budget");return budgets.save(b);}
}