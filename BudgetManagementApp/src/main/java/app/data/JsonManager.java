package app.data;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Generic JSON file manager using Gson.
 * Provides read/write operations for any serializable type to/from a JSON file.
 *
 * <p>SOLID — SRP: Only responsible for JSON I/O operations.</p>
 * <p>SOLID — OCP: Generic type parameter means no changes needed for new model types.</p>
 *
 * <p>Design Pattern — Utility/Helper class used by {@link FileDatabase}.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class JsonManager {

    /** Gson instance configured for pretty-printed output. */
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Reads a list of objects from a JSON file.
     *
     * @param <T>      type of list elements
     * @param filePath path to the JSON file
     * @param type     Gson TypeToken for List&lt;T&gt;
     * @return list of deserialized objects, or empty list if file missing/empty
     */
    public static <T> List<T> readList(String filePath, Type type) {
        try {
            Path path = Paths.get(filePath);
            if (!Files.exists(path) || Files.size(path) == 0) {
                return new ArrayList<>();
            }
            try (Reader reader = Files.newBufferedReader(path)) {
                List<T> result = GSON.fromJson(reader, type);
                return result != null ? result : new ArrayList<>();
            }
        } catch (IOException e) {
            System.err.println("[JsonManager] Read error for " + filePath + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Writes a list of objects to a JSON file (overwrites existing content).
     *
     * @param <T>      type of list elements
     * @param filePath path to the JSON file
     * @param data     list of objects to serialize
     */
    public static <T> void writeList(String filePath, List<T> data) {
        try {
            Path path = Paths.get(filePath);
            Files.createDirectories(path.getParent());
            try (Writer writer = Files.newBufferedWriter(path)) {
                GSON.toJson(data, writer);
            }
        } catch (IOException e) {
            System.err.println("[JsonManager] Write error for " + filePath + ": " + e.getMessage());
        }
    }
}