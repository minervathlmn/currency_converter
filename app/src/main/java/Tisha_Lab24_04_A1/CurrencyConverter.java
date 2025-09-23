package Tisha_Lab24_04_A1;


public class CurrencyConverter {

    /**
     * Static method to convert from one currency to another
     * @param c1, the currency code for the currency being converted from
     * @param c2, the currency code for the currency being converted to
     * @param amount, amount of the initial currency to be converted
     * @return, the new amount of in the new currency
     */
    public static double convertCurrency(ApplicationCurrency c1, ApplicationCurrency c2, double amount) {
        String c2Symbol = c2.getSymbol();
        try {
            // Get the application currency for c1
            double conversionRate = c1.getMostRecentRateToOtherCurrency(c2Symbol);
            double newAmount = amount * conversionRate;
            return newAmount;
        } catch (Exception e) {
            System.out.println("Unable to convert from " + c1 + " to " + c2);
        }
        // Return in case exception not caught
        return -1;
    }

}