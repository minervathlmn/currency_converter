package Tisha_Lab24_04_A1;

import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class currencyDataLoadTest {
    private currencyDataLoad dataLoad;
    @Before
    public void setUp(){
        dataLoad = new currencyDataLoad();
    }

    @Test
    public void testLoadFile(){
        Map<String, Map<String, List<List<Object>>>> matrix = dataLoad.loadFile("currencyData.json");

        assertNotNull("matrix is not empty", matrix);
        assertTrue("matrix has AUD", matrix.containsKey("AUD"));
        assertTrue("matrix has USD", matrix.containsKey("USD"));

        Map<String, List<List<Object>>> audRate = matrix.get("AUD");
        assertNotNull("exists", audRate);
        assertTrue("contains usd", audRate.containsKey("USD"));

        List<List<Object>> usdRate = audRate.get("USD");

        List<Object> firstRate = usdRate.get(0);
        assertEquals("date match", "2024-03-30", firstRate.get(0));
        assertEquals("rate match", 0.75, firstRate.get(1));
    }
    @Test
    public void testgetCurrency(){
        List<String> currencyList = dataLoad.getCurrency("currencyData.json");
        assertNotNull("List is not null", currencyList);
        assertTrue("List contains AUD", currencyList.contains("AUD"));
        assertTrue("List contains USD", currencyList.contains("USD"));
    }

}










