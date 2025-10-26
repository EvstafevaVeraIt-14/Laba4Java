package ru.evstafeva.task4;

import java.util.*;
import java.util.function.Function;

public class Functionn {
    public static <T, P> List<P> transform(List<T> list, Function<T, P> function) {
        List<P> result = new ArrayList<>();
        for (T element : list) {
            result.add(function.apply(element));
        }
        return result;
    }
}
