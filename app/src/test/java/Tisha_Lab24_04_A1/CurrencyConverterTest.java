package Tisha_Lab24_04_A1;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;
import org.junit.Before;

public class CurrencyConverterTest {
    private ApplicationCurrency testCurrency1;
    private ApplicationCurrency testCurrency2;

    @Before
    public void setup() {
        List<List<Object>> AUDtoSGDRates = new ArrayList<>();
        AUDtoSGDRates.add(Arrays.asList("27/08/24", 0.83));
        AUDtoSGDRates.add(Arrays.asList("28/08/24", 0.87));
        AUDtoSGDRates.add(Arrays.asList("29/08/24", 0.84));

        Map<String, List<List<Object>>> toSGDMap = new HashMap<>();
        toSGDMap.put("SGD", AUDtoSGDRates);

        Map<String, Map<String, List<List<Object>>>> AUDRates = new HashMap<>();
        AUDRates.put("AUD", toSGDMap);

        testCurrency1 = new ApplicationCurrency("AUD", AUDRates);

        List<List<Object>> SGDtoAUDRates = new ArrayList<>();
        SGDtoAUDRates.add(Arrays.asList("27/08/24", 1.23));
        SGDtoAUDRates.add(Arrays.asList("28/08/24", 1.24));
        SGDtoAUDRates.add(Arrays.asList("29/08/24", 1.27));

        Map<String, List<List<Object>>> toAUDMap = new HashMap<>();
        toAUDMap.put("AUD", SGDtoAUDRates);

        Map<String, Map<String, List<List<Object>>>> SGDRates = new HashMap<>();
        SGDRates.put("SGD", toAUDMap);

        testCurrency2 = new ApplicationCurrency("SGD", SGDRates);
    }

    @Test
    public void testCurrencyConversion() {

        double convertedAmount = CurrencyConverter.convertCurrency(testCurrency1, testCurrency2, 10);

        assertEquals(8.4, convertedAmount, 0.01);
    }
}
