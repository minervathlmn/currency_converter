package Tisha_Lab24_04_A1;


import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
public class currencyAdd_and_save {
    Map<String, Map<String, List<List<Object>>>> matrix;
    currencyDataLoad load = new currencyDataLoad();
    public currencyAdd_and_save(){
        matrix = load.loadFile("currencyData.json");
    }
    //can add new rate
    public void addExchangeRate(String fromCurrency, String toCurrency, LocalDate date, double rate) {
        List<Object> newRecordRate = new ArrayList<>();
        newRecordRate.add(date.toString());
        newRecordRate.add(rate);
        if (!matrix.containsKey(fromCurrency)) {
            matrix.put(fromCurrency, new HashMap<>());
        }
        Map<String, List<List<Object>>> toCurrencyMap = matrix.get(fromCurrency);
        if (!toCurrencyMap.containsKey(toCurrency)) {
            toCurrencyMap.put(toCurrency, new ArrayList<>());
        }
        List<List<Object>> exchangeRateList = toCurrencyMap.get(toCurrency);
        exchangeRateList.add(newRecordRate);
        saveInToFiles("currencyData.json");
    }

    //as long as admin operate, it can be saved in the file
    public void saveInToFiles(String fileName) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        String path = System.getProperty("user.dir") + File.separator + fileName;
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(path), matrix);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
