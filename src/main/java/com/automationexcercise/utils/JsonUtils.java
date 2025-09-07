package com.automationexcercise.utils;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.PathNotFoundException;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.FileReader;
import java.util.Optional;

public class JsonUtils {
    private static final String JSON_FILE_PATH = "src/test/resources/";
    String jsonFileName, jsonReader;
    public JsonUtils(String jsonFileName) {
        this.jsonFileName = jsonFileName;
        try {
            JSONObject jsonObject = (JSONObject) new JSONParser().parse(new FileReader(JSON_FILE_PATH + jsonFileName));
            this.jsonReader = jsonObject.toJSONString();
        } catch (Exception e) {
            LogUtils.error("Failed to read JSON file from path: " + JSON_FILE_PATH + " - " + e.getMessage());
        }
    }

    public <T> Optional<T> getJsonData(String jsonPath) {
        try {
            return Optional.ofNullable(JsonPath.read(jsonReader, jsonPath));
        } catch (Exception e) {
            if (e instanceof PathNotFoundException) {
                LogUtils.warn("JSON path not found: " + jsonPath);
            } else {
                LogUtils.error("Failed to read JSON data from path: " + jsonPath + " - " + e.getMessage());
            }
            return Optional.empty();
        }
    }

    public String getStringJsonData(String jsonPath) {
        return getJsonData(jsonPath).map(Object::toString).orElse("");
    }
}
