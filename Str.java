package ru.evstafeva.type;

import ru.evstafeva.main.Comparable;

public class Str implements Comparable <Str> { //класс реализует интерфейс для строк
    private String str;

    public Str(String str) {
        this.str = str;
    }

    @Override
    public int сравнить(Str other){
        return this.str.compareTo(other.str); //стандартный метод сравнения строк
    }

    @Override
    public String toString(){
        return str;
    }
}
