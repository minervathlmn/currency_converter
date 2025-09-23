package Tisha_Lab24_04_A1;

import org.junit.jupiter.api.Test;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CurrencySummaryTest {

    @Test
    public void testCalculateAverage() {
        // Arrange: Use real data
        String startDate = "2024-03-30";
        String endDate = "2024-09-06";
        String fromCurrency = "AUD";
        String toCurrency = "USD";

        // Load the currency data using a relative path
        Map<String, Map<String, List<List<Object>>>> currencyMap = loadCurrencyData("currencyData.json");

        // Cast to Map<String, Object> to match the constructor requirement
        Map<String, Object> currencyMapAsObject = (Map<String, Object>) (Map<?, ?>) currencyMap;

        // Create the CurrencySummary object
        CurrencySummary currencySummary = new CurrencySummary(startDate, endDate, fromCurrency, toCurrency, currencyMapAsObject);

        // Act: Call the method
        double actualAverage = currencySummary.calculateAverage();
        System.out.println("Actual average: " + actualAverage);

        // Assert: Compare the actual result with an expected result
        double expectedAverage = (0.75 + 0.72 + 0.65 + 0.67 + 0.7) / 5;
        System.out.println("Expected average: " + expectedAverage);
        assertEquals(expectedAverage, actualAverage, 0.1);
    }

    // Test for the getMaxRate() method
    @Test
    public void testGetMaxRate() {
        // Arrange: Use real data
        String startDate = "2024-03-30";
        String endDate = "2024-09-06";
        String fromCurrency = "AUD";
        String toCurrency = "USD";

        // Load the currency data using a relative path
        Map<String, Map<String, List<List<Object>>>> currencyMap = loadCurrencyData("currencyData.json");

        // Cast to Map<String, Object>
        Map<String, Object> currencyMapAsObject = (Map<String, Object>) (Map<?, ?>) currencyMap;

        // Create the CurrencySummary object
        CurrencySummary currencySummary = new CurrencySummary(startDate, endDate, fromCurrency, toCurrency, currencyMapAsObject);

        // Act: Call the method
        double actualMaxRate = currencySummary.getMaxRate();
        System.out.println("the actual max rate from calc is : "+actualMaxRate);
        // Assert: Compare the actual result with an expected result
        double expectedMaxRate = 0.75;
        assertEquals(expectedMaxRate, actualMaxRate, 0.01);
    }

    // Test for the getMinRate() method
    @Test
    public void testGetMinRate() {
        // Arrange: Use real data
        String startDate = "2024-03-30";
        String endDate = "2024-09-06";
        String fromCurrency = "AUD";
        String toCurrency = "USD";

        // Load the currency data using a relative path
        Map<String, Map<String, List<List<Object>>>> currencyMap = loadCurrencyData("currencyData.json");

        // Cast to Map<String, Object>
        Map<String, Object> currencyMapAsObject = (Map<String, Object>) (Map<?, ?>) currencyMap;

        // Create the CurrencySummary object
        CurrencySummary currencySummary = new CurrencySummary(startDate, endDate, fromCurrency, toCurrency, currencyMapAsObject);

        // Act: Call the method
        double actualMinRate = currencySummary.getMinRate();

        // Assert: Compare the actual result with an expected result
        double expectedMinRate = 0.65;
        assertEquals(expectedMinRate, actualMinRate, 0.01);
    }

    // Test for the calculateStandardDeviation() method
    @Test
    public void testCalculateStandardDeviation() {
        // Arrange: Use real data
        String startDate = "2024-03-30";
        String endDate = "2024-09-06";
        String fromCurrency = "AUD";
        String toCurrency = "USD";

        // Load the currency data using a relative path
        Map<String, Map<String, List<List<Object>>>> currencyMap = loadCurrencyData("currencyData.json");

        // Cast to Map<String, Object>
        Map<String, Object> currencyMapAsObject = (Map<String, Object>) (Map<?, ?>) currencyMap;

        // Create the CurrencySummary object
        CurrencySummary currencySummary = new CurrencySummary(startDate, endDate, fromCurrency, toCurrency, currencyMapAsObject);

        // Act: Call the method
        double actualStdDev = currencySummary.calculateStandardDeviation();

        // Assert: Compare the actual result with an expected result
        double expectedStdDev = calculateExpectedStdDev(new double[]{0.73, 0.72, 0.65, 0.67, 0.70});
        assertEquals(expectedStdDev, actualStdDev, 0.01);
    }

    // Test for the calculateMedian() method
    @Test
    public void testCalculateMedian() {
        // Arrange: Use real data
        String startDate = "2024-03-30";
        String endDate = "2024-09-06";
        String fromCurrency = "AUD";
        String toCurrency = "USD";

        // Load the currency data using a relative path
        Map<String, Map<String, List<List<Object>>>> currencyMap = loadCurrencyData("currencyData.json");

        // Cast to Map<String, Object>
        Map<String, Object> currencyMapAsObject = (Map<String, Object>) (Map<?, ?>) currencyMap;

        // Create the CurrencySummary object
        CurrencySummary currencySummary = new CurrencySummary(startDate, endDate, fromCurrency, toCurrency, currencyMapAsObject);

        // Act: Call the method
        double actualMedian = currencySummary.calculateMedian();

        // Assert: Compare the actual result with an expected result
        double expectedMedian = 0.70;
        assertEquals(expectedMedian, actualMedian, 0.01);
    }

    // Helper method to manually calculate standard deviation for expected value
    private double calculateExpectedStdDev(double[] values) {
        double sum = 0.0, standardDeviation = 0.0;
        int length = values.length;

        for (double num : values) {
            sum += num;
        }

        double mean = sum / length;

        for (double num : values) {
            standardDeviation += Math.pow(num - mean, 2);
        }

        return Math.sqrt(standardDeviation / length);
    }

    // Helper method to load the JSON data using a relative path
    private Map<String, Map<String, List<List<Object>>>> loadCurrencyData(String relativePath) {
        try {
            // Create an ObjectMapper instance to handle the JSON parsing
            ObjectMapper objectMapper = new ObjectMapper();

            // Load the file from the relative path provided and parse it into a more specific Map structure
            return objectMapper.readValue(new File(relativePath), new TypeReference<Map<String, Map<String, List<List<Object>>>>>() {});
        } catch (IOException e) {
            // Handle any exceptions that occur during file loading
            throw new RuntimeException("Failed to load currency data: " + e.getMessage());
        }
    }
}
