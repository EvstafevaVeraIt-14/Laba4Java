package ru.evstafeva.task4;

import java.util.*;
import java.util.function.*;

public class Collection {
    public static <T, P> P collect(
            List<T> list,
            Supplier<P> collectionFactory,
            BiConsumer<P, T> transmittingValues
    ) {
        P result = collectionFactory.get();
        for (T element : list) {
            transmittingValues.accept(result, element);
        }
        return result;
    }
}
