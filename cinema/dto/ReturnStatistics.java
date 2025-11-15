package cinema.dto;

public class ReturnStatistics {

    private final int income;
    private final int available;
    private final int purchased;

    public ReturnStatistics(int income, int available, int purchased) {
        this.income = income;
        this.available = available;
        this.purchased = purchased;
    }

    public int getIncome() {
        return this.income;
    }

    public int getAvailable() {
        return this.available;
    }

    public int getPurchased(){
        return this.purchased;
    }

}
