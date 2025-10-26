package ru.evstafeva.list;

import java.util.Arrays;

public class ImmutableList <T>{
    private final T[] values;

    @SafeVarargs
    public ImmutableList(T... elements) { //конструкто заполнения поэлементно
        if (elements == null) {
            throw new IllegalArgumentException("Массив значений не может быть пустым.");
        }
        this.values = Arrays.copyOf(elements, elements.length);
    }

    public ImmutableList(ImmutableList<T> list) { //конструктор копирования
        if (list == null) {
            throw new IllegalArgumentException("Массив значений не может быть пустым.");
        }
        this.values = Arrays.copyOf(list.values, list.size());
    }

    public T positionN(int index) { // метод для получения значения по индексу
        if (index < 0 || index >= size()) {
            throw new IndexOutOfBoundsException("Значение индекса не может выходить за диапазон значений массива.");
        }
        return values[index];
    }

    public ImmutableList<T> replacementValue(int index, T value) { // метод для замены элемента по индексу
        if (index < 0 || index >= size()) {
            throw new IndexOutOfBoundsException("Значение индекса не может выходить за диапазон значений массива.");
        }
        T[] newArr = Arrays.copyOf(values, values.length);
        newArr[index] = value;
        return new ImmutableList<>(newArr);
    }

    public T[] toArray() { // метод копирования массива
        return Arrays.copyOf(values, values.length);
    }

    public boolean isEmpty() { // метод для проверки на пустоту
        return (values.length == 0);
    }

    public int size() { // метод возврата размера
        return values.length;
    }

    @Override
    public String toString() {
        return Arrays.toString(values);
    }
}
