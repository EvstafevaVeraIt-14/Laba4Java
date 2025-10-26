package ru.evstafeva.task4;

import java.util.*;
import java.util.function.BinaryOperator;

//public static <T> T reduceOld(List<T> list, BinaryOperator<T> operator) {
//    T result = list.get(0); // NullPointerException или null, если list пустой
//
//    for (int i = 1; i < list.size(); i++) {
//        result = operator.apply(result, list.get(i));
//    }
//    return result;
//}

public class Reduction {
    public static <T> T reduce(List<T> list, BinaryOperator<T> operator, T identity) {
        if (list == null || list.isEmpty()) {
            return identity;
        }

        T result = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            result = operator.apply(result, list.get(i));
        }
        return result;
    }
}