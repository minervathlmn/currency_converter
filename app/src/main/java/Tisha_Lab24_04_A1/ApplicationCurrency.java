package Tisha_Lab24_04_A1;

import java.time.LocalDate;
import java.util.*;


class ApplicationCurrency {
    private String symbol;
    private Map<String, Map<String, List<List<Object>>>> rates;
    private static String currentDate;


    /**
     * Initialises an ApplicationCurrency object, which stores data of a specific currency
     * @param symbol, currency's symbol
     * @param rates, list of rates to other currencies
     */
    public ApplicationCurrency(String symbol, Map<String, Map<String, List<List<Object>>>> rates) {
        setSymbol(symbol);
        this.rates = rates;
        // Will need to handle date issue
        currentDate = LocalDate.now().toString();
    }


    /**
     * Getter method for the currency's symbol
     * @return, currency symbol
     */
    public String getSymbol() { return this.symbol; }


    /**
     * Setter method for the currency's symbol
     * @param symbol, new currency symbol
     */
    public void setSymbol(String symbol) {
        // Validity checks to ensure uniformity across symbols
        if (symbol.length() == 3) {
            this.symbol = symbol;
        } else if (symbol.length() < 3) {
            this.symbol = String.format("%-3s", symbol);
        } else if (symbol.length() > 3) {
            this.symbol = symbol.substring(0, 3);
        } else {
            throw new IllegalArgumentException("Invalid symbol");
        }
    }

    /**
     * Getting the most recent rate to another currency
     * @param toSymbol, currency symbol of desired currency
     * @return
     */
    public double getMostRecentRateToOtherCurrency(String toSymbol) {
        if (rates.containsKey(symbol)){
            Map<String, List<List<Object>>> toSymbolMap = rates.get(symbol);
            if (toSymbolMap.containsKey(toSymbol)){
                List<List<Object>> rateList = toSymbolMap.get(toSymbol);
                List<Object> mostRecentRate = rateList.get(rateList.size() - 1);
                return (double) mostRecentRate.get(1);
            }
        }
        // Return -1 if there is no valid currency and it Exception is not caught
        return -1;
    }


    /**
     * Getting rate to another currency given a specific date
     * @param toSymbol, currency symbol of desired currency
     * @param date, date of rate
     * @return
     */
    public double getRateToOtherCurrencyByDate(String toSymbol, String date) {
        if (rates.containsKey(symbol)) {
            Map<String, List<List<Object>>> toSymbolMap = rates.get(symbol);
            if (toSymbolMap.containsKey(toSymbol)) {
                List<List<Object>> rateList = toSymbolMap.get(toSymbol);
                for (List<Object> rate : rateList) {
                    if (rate.get(0).equals(date)) {
                        return (double) rate.get(1);
                    }
                }
            }
        }
        // Return -1 if there is no valid currency
        return -1;
    }


    /**
     * Method to get the list of rates associated with another currency
     * @param toSymbol, symbol of currency whose rates want to be acquired.
     * @return
     */
    public List<List<Object>> getRateList(String toSymbol) {
        if (rates.containsKey(symbol)) {
            Map<String, List<List<Object>>> toSymbolMap = rates.get(symbol);
            return toSymbolMap.get(toSymbol);
        }
        return null;
    }

}









