package org.example;

import java.io.IOException;

public class Main {
    public static void main(String[] args)throws IOException {
        String command=args[0];
        ExpenseManager manager=new ExpenseManager();
        manager.load();//加载数据
        switch (command) {
            case "add" -> manager.addExpense(args[1],Integer.parseInt(args[2]),Integer.parseInt(args[3]),args[4]);
            case "update" -> manager.updateExpense(Integer.parseInt(args[1]),Integer.parseInt(args[2]));
            case "delete" -> manager.deleteExpense(Integer.parseInt(args[1]));
            case "list" -> {
                if(args.length>=2){
                    try{
                        manager.listExpense(Integer.parseInt(args[1]));//尝试月份查找
                    }catch (NumberFormatException e){
                        manager.listExpense(args[1]);//失败则尝试按类别查找
                    }
                }
                else manager.listExpense();
            }
            case "summary" -> {
                if(args.length>=2){
                    try{
                        manager.getTotalSummary(Integer.parseInt(args[1]));
                    }catch (NumberFormatException e){
                        manager.getTotalSummary(args[1]);
                    }
                }
                else manager.getTotalSummary();
            }
            case "budget" ->manager.setBudget(Integer.parseInt(args[1]));
            case "help" -> manager.help();
            default -> System.out.println("未知的命令: " + command);
        }
        }
}