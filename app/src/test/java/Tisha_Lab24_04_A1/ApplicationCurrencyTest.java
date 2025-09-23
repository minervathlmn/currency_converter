package Tisha_Lab24_04_A1;

import org.checkerframework.checker.units.qual.A;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;
import org.junit.Before;

public class ApplicationCurrencyTest {
    private ApplicationCurrency testCurrency1;


    @Before
    public void createCurrencyObject() {
        List<List<Object>> AUDtoSGDRate = new ArrayList<>();
        AUDtoSGDRate.add(Arrays.asList("27/08/24", 0.83));
        AUDtoSGDRate.add(Arrays.asList("28/08/24", 0.87));
        AUDtoSGDRate.add(Arrays.asList("29/08/24", 0.84));

        Map<String, List<List<Object>>> AUDtoSGD = new HashMap<>();
        AUDtoSGD.put("SGD", AUDtoSGDRate);

        Map<String, Map<String, List<List<Object>>>> AUDRates = new HashMap<>();
        AUDRates.put("AUD", AUDtoSGD);
        testCurrency1 = new ApplicationCurrency("AUD", AUDRates);
    }

    @Test
    public void testGetSymbol() {
        String symbol = testCurrency1.getSymbol();
        assertEquals("AUD", symbol);
    }

    @Test public void testSetSymbol() {
        testCurrency1.setSymbol("USD");
        String symbol = testCurrency1.getSymbol();
        assertEquals("USD", symbol);
    }

    @Test public void testShortSymbol() {
        testCurrency1.setSymbol("US");
        String symbol = testCurrency1.getSymbol();
        assertEquals("US ", symbol);
        assertFalse("US" == symbol);
    }

    @Test public void testLongSymbol() {
        testCurrency1.setSymbol("AUDollar");
        String symbol = testCurrency1.getSymbol();
        assertEquals("AUD", symbol);
        assertFalse("AUDollar" == symbol);
    }

    @Test public void testConstructor() {
        ApplicationCurrency currency = new ApplicationCurrency("AU", null);
        String symbol = currency.getSymbol();
        assertFalse("AU" == symbol);
        assertEquals("AU ", symbol);

        ApplicationCurrency currency2 = new ApplicationCurrency("AUDOLLAR", null);
        String symbol2 = currency2.getSymbol();
        assertFalse("AUDOLLAR" == symbol2);
        assertEquals("AUD", symbol2);
    }

    @Test
    public void testGetMostRecentRateToOtherCurrency() {
//        double rate = testCurrency1.
        double rate = testCurrency1.getMostRecentRateToOtherCurrency("SGD");
        assertEquals(0.84, rate, 0.01);
    }
}