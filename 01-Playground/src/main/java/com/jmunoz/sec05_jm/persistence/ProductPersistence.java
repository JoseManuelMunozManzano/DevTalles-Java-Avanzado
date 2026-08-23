package com.jmunoz.sec05_jm.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.jmunoz.sec05_jm.model.Product;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ProductPersistence {
    private static final String FILE_PATH = "products.json";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void saveProducts(List<Product> products) {
        try (Writer writer = new FileWriter(FILE_PATH)) {
            gson.toJson(products, writer);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static List<Product> loadProducts() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(FILE_PATH)) {
            // Las listas en tiempo de ejecución son genéricas y eso da problemas
            // que solucionamos con Type.
            // Ahora al ejecutar fromJson() se transforma a una List<Product>
            Type listType = new TypeToken<List<Product>>() {}.getType();
            return gson.fromJson(reader, listType);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
