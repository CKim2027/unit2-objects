public class MarketMonitor {
    private double currentPrice;
private double tickChange;
private double lowestPrice;
private double highestPrice;
private int totalTicks;
private double priceSum;
public MarketMonitor(){
    totalTicks=0;
    currentPrice=0; tickChange=0; highestPrice=0; lowestPrice=0; priceSum=0;

}
public double getAveragePrice(){
    return priceSum/totalTicks;
}

 public void processTick(double price)
    {
       currentPrice = price;

        // Calculate total ticks and sum
        totalTicks++;
        priceSum += currentPrice;

        // First tick initializes high and low
        if (totalTicks == 1) {
            highestPrice = currentPrice;
            lowestPrice = currentPrice;
        } else if (currentPrice > highestPrice) {
            highestPrice = currentPrice;
        } else if (currentPrice < lowestPrice) {
            lowestPrice = currentPrice;
        }
    }



    public String toString()
    {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}

/*
1. We can find the highest, lowest, and average price without
   storing every price because we only need to keep track of
   the current price, highest price, lowest price, total ticks,
   and sum of all prices. We update these variables whenever
   a new price arrives.

2. If lowestPrice is initialized to 0 and there is no first-tick
   case, the program will print 0.00 for Low because stock prices
   are positive and will never be less than zero.

3. If we forget to read the next line at the bottom of the loop,
   the program will repeatedly process the same line forever.

4. These variables are instance variables because they need to
   maintain their values between calls to processTick(). Local
   variables would be reset every time the method is called.

5. We cannot accurately find the median using only these tracking
   variables because finding the median requires knowing the
   middle value or values after organizing all the prices. We
   would need to store more information about the prices.
*/