package com.jmunoz.sec03;

import com.jmunoz.sec03.dto.ProductDto;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Lec16ManejoAvanzadoColeccionesConStream {

    static void main() {
        List<ProductDto> products = List.of(
                new ProductDto("Notebook", 1200.0),
                new ProductDto("Mouse", 25.5),
                new ProductDto("Keyboard", 55.0),
                new ProductDto("Keyboard", 89.0) // Para el ejemplo de conversión entre colecciones: List a Map
        );

        // Esta lista de productos la mapeamos, dejando el precio con un 10% de descuento, quedando:
        // List<String> list = List.of("Notebook: $1080.00", "Mouse: $22.95", "Keyboard: $49.50");
        List<String> discountedProducts = products.stream()
                .map(p -> new ProductDto(p.name(), p.price() * 0.9))
                .map(p -> String.format("%s: $%.2f",p.name(), p.price()))
                .toList();
        System.out.println(discountedProducts);

        // Agrupación avanzada (por el rango de precio)
        Map<String, List<ProductDto>> byPriceRange = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.price() > 50.0 ? "Caro" : "Barato"
                ));
        System.out.println(byPriceRange);

        // Contador avanzado (por el rango de precio)
        // Dentro del Map el String guarda si es Caro o Barato y el Long guarda la cantidad de cada tipo.
        Map<String, Long> countByRange = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.price() > 50.0 ? "Caro" : "Barato",
                        Collectors.counting()
                ));
        System.out.println(countByRange);

        // Reducción matemática
        // Transforma los elementos de una colección a un único valor.
        Double total = products.stream()
                .map(p -> p.price())
                .reduce(0.0, (sum, price) -> sum + price);  // Indicamos que parta de 0, luego el acumulador y lo que se suma.
        System.out.println(total);

        // Reducción a String
        // Resumen de los productos
        String productSummary = products.stream()
                .map(p -> p.name() + "( $" + p.price() + " )")
                .reduce("", (s1, s2) -> {
                    if (s1.isEmpty()) {
                        return s2;
                    } else {
                        return s1 + " | " + s2;
                    }
                });
        System.out.println(productSummary);

        // Conversión entre colecciones:
        // Desde List a Set
        Set<Double> uniquePrices = products.stream()
                .map(ProductDto::price)
                .collect(Collectors.toSet());
        System.out.println(uniquePrices);

        // Conversión entre colecciones:
        // Desde List a Diccionario (Map)
        Map<String, Double> productMap = products.stream()
                .collect(Collectors.toMap(
                        ProductDto::name,
                        ProductDto::price,
                        // Ver que hacemos con las claves duplicadas (si no hacemos nada da error duplicateKeyException)
                        // En este ejemplo nos quedamos con el valor viejo.
                        (oldValue, newValue) -> oldValue
                ));
        System.out.println(productMap);

        // Conversión entre colecciones
        // Desde Map a List
        List<ProductDto> expensiveProducts = productMap.entrySet().stream()
                .filter(e -> e.getValue() > 50.0)
                .map(e -> new ProductDto(e.getKey(), e.getValue()))
                .toList();
        System.out.println(expensiveProducts);
    }
}
