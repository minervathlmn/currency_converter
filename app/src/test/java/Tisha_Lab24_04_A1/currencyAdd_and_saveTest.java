package Tisha_Lab24_04_A1;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class currencyAdd_and_saveTest {
    private currencyAdd_and_save matrix;

    @Before
    public void setUp() {
        matrix = new currencyAdd_and_save();
    }
    @After
    public void  tearDown(){
        removeCurrencyPair("AUD", "CNY");
        removeCurrencyPair("USD", "CNY");
        removeCurrencyPair("IDR", "CNY");
    }

    @Test
    public void testAddExchangeRatePair() {
        matrix.addExchangeRate("AUD", "CNY", LocalDate.now(), 4.81);

        Map<String, List<List<Object>>> audRate = matrix.matrix.get("AUD");
        assertNotNull("AUD needs have rate", audRate);
        assertTrue("AUD needs contain CNY", audRate.containsKey("CNY"));

        List<List<Object>> cnyRate = audRate.get("CNY");
        assertNotNull("CNY needs exist", cnyRate);
        List<Object> latestRate = cnyRate.get(cnyRate.size() - 1);
        assertEquals("Date should match", LocalDate.now().toString(), latestRate.get(0));
        assertEquals("Rate should match", 4.81, latestRate.get(1));
    }

    @Test
    public void testAddExchangeRate() {
        LocalDate firstDate = LocalDate.of(2024, 9, 2);
        LocalDate secondDate = LocalDate.of(2024, 9, 6);

        matrix.addExchangeRate("USD", "CNY", firstDate, 7.9);
        matrix.addExchangeRate("USD", "CNY", secondDate, 7.7);

        Map<String, List<List<Object>>> usdRate = matrix.matrix.get("USD");
        assertNotNull("USD should have rates", usdRate);
        assertTrue("USD should contain CNY", usdRate.containsKey("CNY"));

        List<List<Object>> cnyRate = usdRate.get("CNY");
        List<Object> firstRate = cnyRate.get(0);
        List<Object> secondRate = cnyRate.get(1);
        assertEquals("First date should match", firstDate.toString(), firstRate.get(0));
        assertEquals("First rate should match", 7.9, firstRate.get(1));
        assertEquals("Second date should match", secondDate.toString(), secondRate.get(0));
        assertEquals("Second rate should match", 7.7, secondRate.get(1));
    }

    @Test
    public void testSaveToFile() {
        matrix.addExchangeRate("IDR", "CNY", LocalDate.now(), 0.83);
        try {
            matrix.saveInToFiles("currencyData.json");
        } catch (Exception e) {
            fail("Saving to file should not throw an exception: " + e.getMessage());
        }
    }
    private void removeCurrencyPair(String from, String to) {
        if (matrix.matrix.containsKey(from)) {
            Map<String, List<List<Object>>> toCurrencyMap = matrix.matrix.get(from);

            if (toCurrencyMap.containsKey(to)) {
                toCurrencyMap.remove(to);

                if (toCurrencyMap.isEmpty()) {
                    matrix.matrix.remove(from);
                }
                matrix.saveInToFiles("currencyData.json");
            }
        }
    }
}
