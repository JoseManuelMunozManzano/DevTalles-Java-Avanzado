package com.jmunoz.sec08;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

// Vemos la velocidad tanto de un Stream normal como de un ParallelStream.
// Stream también es muy rápido, así que si el set de datos es muy pequeño, no tiene sentido usar hilos.
public class Lec02ParallelStreamVsStreamBenchmark {
    static void main() {
        Set<Integer> set = IntStream.range(1, 100_000_000)
                .boxed()
                .collect(Collectors.toSet());

        long start = System.currentTimeMillis();
        set.stream().map(i -> i * i).count();
        long end = System.currentTimeMillis();
        System.out.println("Stream: " + (end - start) + "ms");

        start = System.currentTimeMillis();
        set.parallelStream().map(i -> i * i).count();
        end = System.currentTimeMillis();
        System.out.println("Parallel Stream: " + (end - start) + "ms");
    }
}
