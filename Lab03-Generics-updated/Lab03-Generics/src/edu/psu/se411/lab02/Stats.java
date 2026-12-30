package edu.psu.se411.lab02;

import java.util.List;
import java.util.NoSuchElementException;

public class Stats {

    public static <T extends Comparable<? super T>> T max(List<T> items) {

        if (items.isEmpty()) {
            throw new NoSuchElementException();
        }

        T biggest = items.get(0);

        for (T item : items) {
            if (item.compareTo(biggest) > 0) {
                biggest = item;
            }
        }

        return biggest;
    }
    public static double sum(List<? extends Number> items) {
        double total = 0.0;

        for (Number item : items) {
            total += item.doubleValue();
        }

        return total;
    }
}