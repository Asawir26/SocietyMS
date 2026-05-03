package models;

/**
 * Budget – UC06: Track Budget
 * Finance head records and tracks budget allocated for society events.
 */
public class Budget {
    private int budgetId;
    private int societyId;
    private double totalAllocated;
    private double totalSpent;

    public Budget(int budgetId, int societyId, double totalAllocated) {
        this.budgetId       = budgetId;
        this.societyId      = societyId;
        this.totalAllocated = totalAllocated;
        this.totalSpent     = 0.0;
    }

    // Business logic – UC06: check before adding expenditure
    public boolean canSpend(double amount) {
        return (totalSpent + amount) <= totalAllocated;
    }

    public boolean addExpenditure(double amount) {
        if (!canSpend(amount)) return false; // budget exceeded
        totalSpent += amount;
        return true;
    }

    public double getRemainingBudget() {
        return totalAllocated - totalSpent;
    }

    // Getters
    public int getBudgetId()          { return budgetId; }
    public int getSocietyId()         { return societyId; }
    public double getTotalAllocated() { return totalAllocated; }
    public double getTotalSpent()     { return totalSpent; }

    // Setters
    public void setTotalAllocated(double amount) { this.totalAllocated = amount; }

    @Override
    public String toString() {
        return "Budget[society=" + societyId
                + ", allocated=" + totalAllocated
                + ", spent=" + totalSpent
                + ", remaining=" + getRemainingBudget() + "]";
    }
}
