package splitwise.service;

import splitwise.model.*;

import java.util.List;

public class ExpenseService {

    public static Expense createExpense(ExpenseType expenseType, double amount, User paidBy, List<Split> splits,
            ExpenseMetadata expenseMetadata) {
        switch (expenseType) {
            case EXACT:
                return new Expense("EXP" + System.currentTimeMillis(), amount, paidBy, splits, expenseMetadata,
                        expenseType);
            case PERCENT:
                for (Split split : splits) {
                    PercentSplit percentSplit = (PercentSplit) split;
                    split.setAmount((amount * percentSplit.getPercent()) / 100.0);
                }
                return new Expense("EXP" + System.currentTimeMillis(), amount, paidBy, splits, expenseMetadata,
                        expenseType);
            case EQUAL:
                int totalSplits = splits.size();
                double splitAmount = ((double) Math.round(amount * 100 / totalSplits)) / 100.0;
                for (Split split : splits) {
                    split.setAmount(splitAmount);
                }
                // Handle rounding issues by adding/subtracting from the first split
                // (simplification for this exercise)
                splits.get(0).setAmount(splitAmount + (amount - splitAmount * totalSplits));
                return new Expense("EXP" + System.currentTimeMillis(), amount, paidBy, splits, expenseMetadata,
                        expenseType);
            default:
                return null;
        }
    }
}
