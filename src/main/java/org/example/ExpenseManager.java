package org.example;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.io.IOException;
import java.util.*;

public class ExpenseManager {
    private static final String FILE_NAME = "expense.json";
    private final ObjectMapper mapper = new ObjectMapper();//json操作核心对象
    private Map<Integer, Expense> expenses = new HashMap<>();//用hash存储expense对象
    private int nextId = 1;
    private int summary=0;//总开销
    private int budget=0;//预算

    public void save() throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_NAME), expenses);
    }

    public void load() throws IOException {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            expenses = mapper.readValue(file, new TypeReference<Map<Integer, Expense>>() {});
            nextId = expenses.isEmpty() ? 1 : Collections.max(expenses.keySet()) + 1;
            for(var expense:expenses.values()){
                summary+=expense.getAmount();
            }
        } else {
            expenses = new HashMap<>();
            nextId = 1;
        }
    }

    public void addExpense(String description, int amount, int month, String category) throws IOException {
        if(amount<=0){
            System.out.println("Error:amount must be positive");
            return;
        }
        if(month<1 || month>12){
            System.out.println("Error:month must be between 1 and 12");
            return;
        }
        Expense expense = new Expense(description,amount,month,category);
        expense.setId(nextId);
        expenses.put(nextId++,expense);
        summary+=amount;
        System.out.println("expenses added, description: "+description+", amount: "+amount+", month: "+month+", category: "+category);
        if(budget!=0&&budget<summary){
            System.out.println("Notice your summary has been greatter than budget");
        }
        this.save();
    }

    public void getTotalSummary(){
        System.out.println("Total Summary : "+summary);
    }

    public void getTotalSummary(int month){
        int monthSummary=expenses.values().stream()
                .filter(e->e.getMonth()==month)
                .mapToInt(Expense::getAmount)
                .sum();
        System.out.println("Summary for month " + month + " : " + monthSummary);
    }

    public  void getTotalSummary(String category){
        int monthSummary=expenses.values().stream()
                .filter(e->e.getCategory().equals(category))
                .mapToInt(Expense::getAmount)
                .sum();
        System.out.println("Summary for category " + category + " : " + monthSummary);
    }

    public void updateExpense(int id,int amount) throws IOException {
        if(amount<=0){
            System.out.println("Error:amount must be positive");
            return;
        }
        Expense expense = expenses.get(id);
        if(expense==null){
            System.out.println("未找到id= "+id+" 的记录");
            return;
        }else{
            summary+=amount-expense.getAmount();
            if(budget!=0&&budget<summary){
                System.out.println("Notice your summary has been greatter than budget");
            }
            expense.setAmount(amount);
            System.out.println("Expense updated successfully (id: "+id+")");
        }
        this.save();
    }

    public void deleteExpense(int id) throws IOException {
        Expense expense = expenses.get(id);
        if(expense==null){
            System.out.println("未找到id= "+id+" 的记录");
            return;
        }else{
            expenses.remove(id);
            summary-=expense.getAmount();
            System.out.println("Expense deleted successfully (id: "+id+")");
        }
        this.save();
    }

//    public void listExpense() {
//        System.out.printf("# %-4s %-10s  %-11s  %s%n", "ID", "Month", "Description", "Amount");
//        for (Expense expense : expenses.values()) {
//            System.out.printf("# %-4d %-10d  %-11s  $%d%n",
//                    expense.getId(), expense.getMonth(), expense.getDescription(), expense.getAmount());
//        }
//    }
//
//    public void listExpense(int month) {
//        System.out.printf("# %-4s %-10s  %-11s  %s%n", "ID", "Month", "Description", "Amount");
//        for(var expense:expenses.values()){
//            if(expense.getMonth()==month){
//                System.out.printf("# %-4d %-10d  %-11s  $%d%n",
//                        expense.getId(), expense.getMonth(), expense.getDescription(), expense.getAmount());
//            }
//        }
//    }
//
//    public void listExpense(String category) {
//        System.out.printf("# %-4s %-10s  %-11s  %s%n", "ID", "Month", "Description", "Amount");
//        for(var expense:expenses.values()){
//            if(expense.getCategory().equals(category)){
//                System.out.printf("# %-4d %-10d  %-11s  $%d%n",
//                        expense.getId(), expense.getMonth(), expense.getDescription(), expense.getAmount());
//            }
//        }
//    }

    private void printExpenseTable(Collection<Expense> expenseList) {
        int maxDescLen = "Description".length();
        for (Expense e : expenseList) {
            maxDescLen = Math.max(maxDescLen, e.getDescription().length());
        }
        String rowFormat = "# %-4d %-10d  %-" + maxDescLen + "s  $%d%n";
        System.out.printf("# %-4s %-10s  %-" + maxDescLen + "s  %s%n", "ID", "Month", "Description", "Amount");
        for (Expense e : expenseList) {
            System.out.printf(rowFormat, e.getId(), e.getMonth(), e.getDescription(), e.getAmount());
        }
    }

    public void listExpense() {
        printExpenseTable(expenses.values());
    }

    public void listExpense(int month) {
        printExpenseTable(expenses.values().stream()
                .filter(e -> e.getMonth() == month)
                .toList());
    }

    public void listExpense(String category) {
        printExpenseTable(expenses.values().stream()
                .filter(e -> e.getCategory().equals(category))
                .toList());
    }

    public void setBudget(int budget){
        this.budget = budget;
        System.out.println("Budget updated successfully");
    }

    public void help() {
        System.out.println("""
                Usage: java org.example.Main <command> [args]

                Commands:
                  add <description> <amount> <month(1-12)> <category>   Add a new expense
                  update <id> <amount>                                   Update expense amount by ID
                  delete <id>                                            Delete expense by ID
                  list [month]                                           List expenses (all or by month)
                  summary [month]                                        Show total summary (or by month)
                  budget <amount>                                        Set monthly budget
                  help                                                   Show this help

                Examples:
                  add lunch 50 3 food
                  list 3
                  summary
                """);
    }
}
