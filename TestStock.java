package java1;

public class TestStock {
    public static void main(String[] args) {
        Stock stock = new Stock("ORCL", "Oracle Corporation");

        stock.previousClosingPrice = 34.5;
        stock.CurrentPrice = 34.35;

        System.out.println("Symbol: " + stock.symbol);
        System.out.println("Name: " + stock.name);
        System.out.printf("Price-change percent: %.2f%%\n", + stock.getChangePercent());
    }
}
