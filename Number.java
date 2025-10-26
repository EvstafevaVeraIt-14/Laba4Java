package ru.evstafeva.type;

import ru.evstafeva.main.Comparable;

public class Number implements Comparable<Number> { //класс реализует интерфейс чисел
    private int value;

    public Number(int value){ //конструктор
        this.value = value;
    }

    public int сравнить(Number other){
        return Integer.compare(this.value, other.value); //стандартный метод сравнения двух чисел
    }

    @Override
    public String toString(){
        return String.valueOf(value);
    }

}
