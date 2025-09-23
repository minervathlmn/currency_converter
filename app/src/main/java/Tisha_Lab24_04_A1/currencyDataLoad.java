package Tisha_Lab24_04_A1;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class currencyDataLoad {
    private Map<String, Map<String, List<List<Object>>>> matrix;

    // load the json file
    public Map<String, Map<String, List<List<Object>>>> loadFile(String filePath) {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        try (FileInputStream inputStream = new FileInputStream(filePath)) {
            matrix = objectMapper.readValue(inputStream, new TypeReference<Map<String, Map<String, List<List<Object>>>>>() {});
            System.out.println("Load successful");
            return matrix;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    // get available currency list from the json file
    public List<String> getCurrency(String filePath){
        ObjectMapper objectMapper = new ObjectMapper();
        List<String> currencyList = new ArrayList<>();
        try (FileInputStream inputStream = new FileInputStream(filePath)) {
            Map<String, Map<String, List<List<Object>>>> data = objectMapper.readValue(inputStream, new TypeReference<Map<String, Map<String, List<List<Object>>>>>() {});
            currencyList.addAll(data.keySet());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return currencyList;
    }
}
