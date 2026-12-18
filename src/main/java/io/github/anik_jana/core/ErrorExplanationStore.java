package io.github.anik_jana.core;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * This class receives the explanations of some java exceptions present in JSON file.
 */
public class ErrorExplanationStore {

    private final Map<String, String> explanations = new HashMap<>();
    private final Gson gson = new Gson();

    private static final Logger logger = LoggerFactory.getLogger(ErrorExplanationStore.class);

    /**
     * Loads the exceptions with their explanations from JSON file.
     *
     * @param filePath Path to the JSON file
     */
    public void loadFromFile(String filePath) {
        TypeToken<Map<String, String>> mapType = new TypeToken<>(){};

        try (FileReader jsonFile = new FileReader(filePath)) {
            Map<String, String> loaded = gson.fromJson(jsonFile, mapType);

            if (loaded != null) {
                explanations.putAll(loaded);
            }
        } catch (JsonSyntaxException e) {
            logger.error("Json file is corrupted: " + e.getMessage());
            System.out.println("It seems something went wrong. Check app/log.app for details.");
        }
        catch (IOException e) {
            logger.error("Could not read JSON file: " + e.getMessage());
            System.out.println("It seems something went wrong. Check app/log.app for details.");
        }
    }

    /**
     * Receives the explanation a java exception.
     *
     * @param exceptionName Accepts the java exception class name.
     * @return Returns the explanation of the exception.
     */
    public String getExplanation(String exceptionName) {
        if (!(exceptionName == null || exceptionName.isBlank()))
            return explanations.getOrDefault(
                    exceptionName,
                    "No custom explanation found for this exception."
            );
        else
            return "No exception name detected in stack trace.";
    }

}
