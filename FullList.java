package ru.evstafeva.list;

import java.util.List;
import java.util.function.Function;

public class FullList<T> {
    public static <T> void fillList(List<T> list, T sampleValue) {
        list.clear(); // Очищаем список перед заполнением

        // Определяем тип по sampleValue и заполняем соответственно
        if (sampleValue instanceof Integer) {
            for (int i = 1; i <= 100; i++) {
                ((List<Integer>) list).add(i);
            }
        } else if (sampleValue instanceof Double) {
            for (int i = 1; i <= 100; i++) {
                ((List<Double>) list).add((double) i);
            }
        }
    }
}

