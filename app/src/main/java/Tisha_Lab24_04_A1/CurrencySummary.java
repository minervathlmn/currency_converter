package Tisha_Lab24_04_A1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class CurrencySummary {

    private String startDate;
    private String endDate;
    private String fromCurrency;
    private String toCurrency;
    private Map<String, Object> currencyMap;
    private List<CurrencyRate> filteredRates;

    public CurrencySummary(String startDate, String endDate, String fromCurrency, String toCurrency, Map<String, Object> currencyMap) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.currencyMap = currencyMap;
        this.filteredRates = filterRates(); // Preprocess and store relevant rates
    }

    private List<CurrencyRate> filterRates() {
        List<CurrencyRate> rates = new ArrayList<>();
        Map<String, Object> fromCurrencyMap = (Map<String, Object>) currencyMap.get(fromCurrency);

        if (fromCurrencyMap != null && fromCurrencyMap.containsKey(toCurrency)) {
            List<List<Object>> rawRates = (List<List<Object>>) fromCurrencyMap.get(toCurrency);

            for (List<Object> rateInfo : rawRates) {
                String date = (String) rateInfo.get(0);

                // Check if the date is within the specified range
                if (isDateWithinRange(date, startDate, endDate)) {
                    double rate = ((Number) rateInfo.get(1)).doubleValue();
                    rates.add(new CurrencyRate(date, rate));
                }
            }
        } else {
            System.out.println("Currency data not found for " + fromCurrency + " to " + toCurrency);
        }

        return rates;
    }

    private boolean isDateWithinRange(String date, String startDate, String endDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        try {
            // Convert date strings to LocalDate for comparison
            LocalDate givenDate = LocalDate.parse(date, formatter);
            LocalDate start = LocalDate.parse(startDate, formatter);
            LocalDate end = LocalDate.parse(endDate, formatter);

            // Check if the given date is within the range [startDate, endDate]
            return (givenDate.isEqual(start) || givenDate.isAfter(start)) &&
                    (givenDate.isEqual(end) || givenDate.isBefore(end));
        } catch (DateTimeParseException e) {
            System.out.println("Error parsing dates: " + e.getMessage());
            return false; // Return false if date parsing fails
        }
    }

    public double calculateAverage() {
        double total = 0.0;

        for (CurrencyRate rate : filteredRates) {
            total += rate.getRate();
        }

        return filteredRates.isEmpty() ? 0.0 : total / filteredRates.size();
    }

    public double calculateMedian() {
        if (filteredRates.isEmpty()) {
            return 0.0;
        }

        List<Double> sortedRates = new ArrayList<>();
        for (CurrencyRate rate : filteredRates) {
            sortedRates.add(rate.getRate());
        }

        sortedRates.sort(Double::compareTo);
        int size = sortedRates.size();

        if (size % 2 == 0) {
            return (sortedRates.get(size / 2 - 1) + sortedRates.get(size / 2)) / 2.0;
        } else {
            return sortedRates.get(size / 2);
        }
    }

    public double calculateStandardDeviation() {
        if (filteredRates.isEmpty()) {
            return 0.0;
        }

        double mean = calculateAverage();
        double sumSquaredDifferences = 0.0;

        for (CurrencyRate rate : filteredRates) {
            double difference = rate.getRate() - mean;
            sumSquaredDifferences += difference * difference;
        }

        double variance = sumSquaredDifferences / filteredRates.size();
        return Math.sqrt(variance);
    }

    // Method to get the maximum exchange rate and its date
    public double getMaxRate() {
        if (filteredRates.isEmpty()) {
            return 0.0; // Return 0.0 or another appropriate value if no data is available
        }

        double minRate = filteredRates.get(0).getRate();
        for (CurrencyRate rate : filteredRates) {
            if (rate.getRate() > minRate) {
                minRate = rate.getRate();
            }
        }
        return minRate;
    }


    // Method to get the minimum exchange rate
    public double getMinRate() {
        if (filteredRates.isEmpty()) {
            return 0.0; // Return 0.0 or another appropriate value if no data is available
        }

        double minRate = filteredRates.get(0).getRate();
        for (CurrencyRate rate : filteredRates) {
            if (rate.getRate() < minRate) {
                minRate = rate.getRate();
            }
        }
        return minRate;
    }
}
