package com.jmunoz.sec08;

import io.reactivex.rxjava3.core.Observable;

public class Lec10FiltrosYCondiciones {

    static void main() {
        Observable<Integer> ages = Observable.just(11, 21, 20, 20, 30, 12, 14, 18, 60, 70);

        // Uso de filter()
//        ages.filter(age -> age >= 21).subscribe(System.out::println);

        // Uso de distinct
//        ages.distinct().subscribe(System.out::println);

        // take
        // Emite los primeros x valores indicados en el parámetro.
//        ages.take(4).subscribe(System.out::println);

        // takeWhite
        // Emite los primeros valores mientras se cumpla la condición.
        // Una vez se deja de cumplir la condición, ya no se emiten valores, incluso aunque
        // siguientes valores vuelvan a cumplir la condición.
        ages.takeWhile(age -> age < 21)
                .subscribe(System.out::println);
    }
}
