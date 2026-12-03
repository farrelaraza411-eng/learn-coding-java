package java1;

public class Stock {
    String symbol;
    String name;
    double previousClosingPrice;
    double CurrentPrice;

    Stock(String newSymbol, String newName) {
        symbol = newSymbol;
        name = newName;
    }

    double getChangePercent() {
        return ((CurrentPrice - previousClosingPrice) / previousClosingPrice * 100);
    }
}
