package com.jmunoz.sec01;

import com.jmunoz.sec01.utils.MathUtils;

public class Lec05RestringirTipos {

    static void main() {
        MathUtils.sum(2, 2);

        // Esto falla debido a la restricción de tipos genéricos del méto-do sum() de MathUtils.
        // MathUtils.sum(2, "");
    }
}
