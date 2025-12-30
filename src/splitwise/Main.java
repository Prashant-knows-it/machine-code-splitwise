package splitwise;

import splitwise.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseManager expenseManager = new ExpenseManager();

        expenseManager.addUser(new User("u1", "User1", "u1@gmail.com", "9876543210"));
        expenseManager.addUser(new User("u2", "User2", "u2@gmail.com", "9876543210"));
        expenseManager.addUser(new User("u3", "User3", "u3@gmail.com", "9876543210"));
        expenseManager.addUser(new User("u4", "User4", "u4@gmail.com", "9876543210"));

        Scanner scanner = new Scanner(System.in);
        while (true) {
            String command = scanner.nextLine();
            String[] commands = command.split(" ");
            String commandType = commands[0];

            switch (commandType) {
                case "SHOW":
                    if (commands.length == 1) {
                        expenseManager.showBalances();
                    } else {
                        expenseManager.showBalance(commands[1]);
                    }
                    break;
                case "EXPENSE":
                    String uId = commands[1];
                    double amount = Double.parseDouble(commands[2]);
                    int noOfUsers = Integer.parseInt(commands[3]);
                    String expenseType = commands[4 + noOfUsers];
                    List<Split> splits = new ArrayList<>();
                    switch (expenseType) {
                        case "EQUAL":
                            for (int i = 0; i < noOfUsers; i++) {
                                splits.add(new EqualSplit(expenseManager.getUserMap().get(commands[4 + i]))); // Accessing
                                // userMap
                                // directly for
                                // simplicity
                                // here,
                                // ideally via
                                // getter or
                                // service
                            }
                            expenseManager.addExpense(ExpenseType.EQUAL, amount, uId, splits, null);
                            break;
                        case "EXACT":
                            for (int i = 0; i < noOfUsers; i++) {
                                splits.add(new ExactSplit(expenseManager.getUserMap().get(commands[4 + i]),
                                        Double.parseDouble(commands[5 + noOfUsers + i])));
                            }
                            expenseManager.addExpense(ExpenseType.EXACT, amount, uId, splits, null);
                            break;
                        case "PERCENT":
                            for (int i = 0; i < noOfUsers; i++) {
                                splits.add(new PercentSplit(expenseManager.getUserMap().get(commands[4 + i]),
                                        Double.parseDouble(commands[5 + noOfUsers + i])));
                            }
                            expenseManager.addExpense(ExpenseType.PERCENT, amount, uId, splits, null);
                            break;
                    }
                    break;
                case "EXIT":
                    return;
            }
        }
    }
}
