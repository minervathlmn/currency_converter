package Tisha_Lab24_04_A1;

import org.checkerframework.checker.units.qual.A;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;
import org.junit.Before;

public class PopularCurrencyViewTest {
    private PopularCurrencyView viewTest1;
    @Before
    public void popularCurrencySetup() {
        //AUD to SGD
        List<List<Object>> AUDtoSGDRate = new ArrayList<>();
        AUDtoSGDRate.add(Arrays.asList("27/08/24", 0.83));
        AUDtoSGDRate.add(Arrays.asList("28/08/24", 0.87));
        AUDtoSGDRate.add(Arrays.asList("29/08/24", 0.84));

        Map<String, List<List<Object>>> AUDtoSGD = new HashMap<>();
        AUDtoSGD.put("SGD", AUDtoSGDRate);

        Map<String, Map<String, List<List<Object>>>> AUDRates = new HashMap<>();
        AUDRates.put("AUD", AUDtoSGD);

        //SGD to AUD
        List<List<Object>> SGDtoAUDRate = new ArrayList<>();
        SGDtoAUDRate.add(Arrays.asList("2024-08-27", 1.23));
        SGDtoAUDRate.add(Arrays.asList("2024-08-28", 1.24));
        SGDtoAUDRate.add(Arrays.asList("2024-08-29", 1.27));

        Map<String, List<List<Object>>> SGDtoAUD = new HashMap<>();
        SGDtoAUD.put("AUD", SGDtoAUDRate);

        Map<String, Map<String, List<List<Object>>>> SGDRates = new HashMap<>();
        SGDRates.put("SGD", SGDtoAUD);

        ApplicationCurrency aud = new ApplicationCurrency("AUD", AUDRates);

        ApplicationCurrency sgd = new ApplicationCurrency("SGD", SGDRates);

        ApplicationCurrency usd = new ApplicationCurrency("USD", new HashMap<>());

        ApplicationCurrency eur = new ApplicationCurrency("EUR", new HashMap<>());

        viewTest1 = new PopularCurrencyView(aud, sgd, usd, eur);
    }

    @Test
    public void testPrintTable() {
        // need to figure out how to test this - as it is currently not
            // returning anything just prints output to console
        viewTest1.printTable();
    }

    @Test
    public void testFluctuation() {
        // will need to modify once date issue is fixed !!
        Fluctuation fluctuation = viewTest1.getFluctuation(viewTest1.getCurrency1(),
                viewTest1.getCurrency2());
        assertEquals(Fluctuation.DECREASE, fluctuation);

        // Test another fluctuation - increase
//        fluctuation = viewTest1.getFluctuation(au, //)
//        );
        fluctuation = viewTest1.getFluctuation(viewTest1.getCurrency2(), viewTest1.getCurrency1());
        assertEquals(Fluctuation.INCREASE, fluctuation);

        // test when there is no change - should be neutral
        List<List<Object>> AUDtoSGDRate = new ArrayList<>();
        AUDtoSGDRate.add(Arrays.asList("2024-08-24", 0.81));
        AUDtoSGDRate.add(Arrays.asList("2024-08-25", 0.81));

        Map<String, List<List<Object>>> AUDtoSGD = new HashMap<>();
        AUDtoSGD.put("SGD", AUDtoSGDRate);

        Map<String, Map<String, List<List<Object>>>> AUDRate = new HashMap<>();
        AUDRate.put("AUD", AUDtoSGD);

        ApplicationCurrency aud = new ApplicationCurrency("AUD", AUDRate);
        ApplicationCurrency sgd = new ApplicationCurrency("SGD", null);
        PopularCurrencyView view = new PopularCurrencyView(aud, sgd, viewTest1.getCurrency3(), viewTest1.getCurrency4());
        fluctuation = view.getFluctuation(aud,sgd);
        assertEquals(Fluctuation.NEUTRAL,fluctuation);

        // test when there is no date to compare - should just be neutral
        ApplicationCurrency nodata = new ApplicationCurrency("JPY", new HashMap<>());
        fluctuation = viewTest1.getFluctuation(nodata, viewTest1.getCurrency1());
        assertEquals(null, fluctuation);
    }
    @Test
    public void testFluctuationString() {
        String fluctuationSymbol = viewTest1.getFluctuationSymbol(viewTest1.getCurrency1(), viewTest1.getCurrency2());
        assertEquals("↓", fluctuationSymbol);

        fluctuationSymbol = viewTest1.getFluctuationSymbol(viewTest1.getCurrency2(), viewTest1.getCurrency1());
        assertEquals("↑", fluctuationSymbol);
    }
    @Test
    public void testGetterMethods() {
        ApplicationCurrency c1 = viewTest1.getCurrency1();
        assertEquals("AUD", c1.getSymbol());

        ApplicationCurrency c2 = viewTest1.getCurrency2();
        assertEquals("SGD", c2.getSymbol());

        ApplicationCurrency c3 = viewTest1.getCurrency3();
        assertEquals("USD", c3.getSymbol());

        ApplicationCurrency c4 = viewTest1.getCurrency4();
        assertEquals("EUR", c4.getSymbol());
    }
    @Test
    public void testSetterMethods() {
        ApplicationCurrency newC1 = new ApplicationCurrency("CAD", null);
        viewTest1.setCurrency1(newC1);
        ApplicationCurrency updatedC1 = viewTest1.getCurrency1();
        assertEquals("CAD", updatedC1.getSymbol());
    }


}
