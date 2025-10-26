package ru.evstafeva.main;

import ru.evstafeva.errors.Check;
import ru.evstafeva.list.FullList;
import ru.evstafeva.list.ImmutableList;
import ru.evstafeva.task4.Collection;
import ru.evstafeva.task4.Filter;
import ru.evstafeva.task4.Functionn;
import ru.evstafeva.task4.Reduction;
import ru.evstafeva.type.Number;
import ru.evstafeva.type.Str;

import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Check check = new Check();

        int choice, choice1, num1, num2, creationChoice, index1, replaceIndex, newValue, intSize, strSize, index2, strReplaceIndex, choice3;
        while (true) {
            System.out.println("\nНомер задания:");
            System.out.println("1 - 1.3/1.6: Сравнимое и обобщенный изменяемый массив");
            System.out.println("2 - 2.4: Заполнение списка.");
            System.out.println("3 - 1-4: Функция, фильтр, Сокращение, Коллекционирование.");
            System.out.print("Ваш выбор: ");
            choice = check.checkAnInteger();
            switch (choice) {
                case 1:{
                    System.out.println("\nНомер подзадания:");
                    System.out.println("1 - 1.3: Сравнимое");
                    System.out.println("2 - 1.6: Обобщенный изменяемый массив");
                    System.out.print("Ваш выбор: ");
                    choice1 = check.checkAnInteger();
                    switch (choice1) {
                        case 1:{
                            System.out.println("\nСравнимое.\n" +
                                    "Создайте ссылочный тип Сравнимое, гарантирующий наличие по данной ссылке метода со\n" +
                                    "следующими характеристиками:\n" +
                                    "\uF0B7 Называется “сравнить”\n" +
                                    "\uF0B7 Принимает объект.\n" +
                                    "\uF0B7 Тип принимаемого объекта может быть изменен без изменения самого Сравнимого.\n" +
                                    "\uF0B7 Возвращает целое число.\n");
                            System.out.println("------Сравнение чисел------");
                            System.out.print("Введите первое число: ");
                            num1 = check.checkAnInteger();
                            System.out.print("Введите второе число: ");
                            num2 = check.checkAnInteger();

                            Number N1 = new Number(num1);
                            Number N2 = new Number(num2);

                            System.out.println("\nРезультаты сравнения чисел:");
                            System.out.println(N1 + " сравнить с " + N2 + ": " + N1.сравнить(N2));

                            System.out.println("------Сравнение строк------");
                            System.out.print("Введите первую строку: ");
                            String str1 = scanner.nextLine();
                            System.out.print("Введите вторую строку: ");
                            String str2 = scanner.nextLine();

                            Str string1 = new Str(str1);
                            Str string2 = new Str(str2);

                            System.out.println("\nРезультаты сравнения строк:");
                            System.out.println(string1 + " сравнить с " + string2 + ": " + string1.сравнить(string2));
                            break;
                        }
                        case 2: {
                            System.out.println("\nОбобщенный изменяемый массив\n" +
                                    "Измените решение любой задачи 2.2.1 таким образом, чтобы тип хранимого в массиве значения\n" +
                                    "задавался во время создания объекта.\n");
                            ImmutableList list = null;
                            System.out.println("\n---------Создание нового списка---------\n");
                            System.out.println("1 - Создать из массива чисел");
                            System.out.println("2 - Создать из массива строк");
                            System.out.print("Ваш выбор: ");

                            creationChoice = check.checkAnInteger();
                            switch (creationChoice) {
                                case 1: {
                                    System.out.print("Введите размер массива чисел: ");
                                    intSize = check.checkAnInteger();

                                    Integer[] intArray = new Integer[intSize];
                                    for (int i = 0; i < intSize; i++) {
                                        System.out.print("Введите число для позиции " + i + ": ");
                                        intArray[i] = check.checkAnInteger();
                                    }

                                    ImmutableList<Integer> intList = new ImmutableList<>(intArray);
                                    System.out.println("Созданный массив чисел: " + intList);

                                    // Операции с массивом чисел
                                    System.out.println("\n--- Операции с массивом чисел ---");
                                    System.out.print("Введите индекс для получения элемента: ");
                                    index1 = check.checkAnInteger();
                                    try {
                                        System.out.println("Элемент по индексу " + index1 + ": " + intList.positionN(index1));
                                    } catch (IndexOutOfBoundsException e) {
                                        System.out.println("Ошибка: " + e.getMessage());
                                    }

                                    System.out.print("Введите индекс для замены элемента: ");
                                    replaceIndex = check.checkAnInteger();
                                    System.out.print("Введите новое значение: ");
                                    newValue = check.checkAnInteger();

                                    try {
                                        ImmutableList<Integer> modifiedIntList = intList.replacementValue(replaceIndex, newValue);
                                        System.out.println("Исходный массив: " + intList);
                                        System.out.println("Измененный массив: " + modifiedIntList);
                                    } catch (IndexOutOfBoundsException e) {
                                        System.out.println("Ошибка: " + e.getMessage());
                                    }
                                    break;
                                }
                                case 2: {
                                    System.out.println("\n--- Создание массива строк ---");
                                    System.out.print("Введите размер массива строк: ");
                                    strSize = check.checkAnInteger();

                                    String[] strArray = new String[strSize];
                                    for (int i = 0; i < strSize; i++) {
                                        System.out.print("Введите строку для позиции " + i + ": ");
                                        strArray[i] = scanner.nextLine();
                                    }

                                    ImmutableList<String> strList = new ImmutableList<>(strArray);
                                    System.out.println("Созданный массив строк: " + strList);

                                    // Операции с массивом строк
                                    System.out.println("\n--- Операции с массивом строк ---");

                                    System.out.print("Введите индекс для получения элемента: ");
                                    index2 = check.checkAnInteger();
                                    try {
                                        System.out.println("Элемент по индексу " + index2 + ": " + strList.positionN(index2));
                                    } catch (IndexOutOfBoundsException e) {
                                        System.out.println("Ошибка: " + e.getMessage());
                                    }

                                    System.out.print("Введите индекс для замены элемента: ");
                                    strReplaceIndex = check.checkAnInteger();
                                    System.out.print("Введите новую строку: ");
                                    String newString = scanner.nextLine();

                                    try {
                                        ImmutableList<String> modifiedStrList = strList.replacementValue(strReplaceIndex, newString);
                                        System.out.println("Исходный массив: " + strList);
                                        System.out.println("Измененный массив: " + modifiedStrList);
                                    } catch (IndexOutOfBoundsException e) {
                                        System.out.println("Ошибка: " + e.getMessage());
                                    }
                                    break;
                                }
                                default:
                                    System.out.println("Недопустимый выбор.");
                                    break;
                            }
                            break;
                        }
                        case 0: {
                            System.out.println("Выход из программы");
                            return;
                        }
                        default:
                            System.out.println("Неверный выбор, попробуйте снова");
                    }
                    break;
                }
                case 2: {
                    System.out.println("\nЗаполнение списка.\n" +
                            "Создайте метод, который принимает список чисел (стандартный или из задачи 3.1.6) и заполняет\n" +
                            "его значениями от 1 до 100. Метод должен принимать список с более чем одной параметризацией.");
                    List<Integer> intList = new ArrayList<>();
                    FullList.fillList(intList, 0);

                    List<Double> doubleList = new ArrayList<>();
                    FullList.fillList(doubleList, 0.0);

                    System.out.println("List<Integer>: " + intList.subList(0, 100));
                    System.out.println("List<Double>: " + doubleList.subList(0, 100));
                    break;
                }
                case 3:{
                    System.out.println("\nНомер подзадания:");
                    System.out.println("1 - Функция");
                    System.out.println("2 - Фильтр");
                    System.out.println("3 - Сокращение");
                    System.out.println("2 - Коллекционирование");
                    System.out.print("Ваш выбор: ");
                    choice3 = check.checkAnInteger();
                    switch (choice3) {
                        case 1:{
                            System.out.println("\nФункция.\n" +
                                    "Разработайте такой метод, который будет принимать список значений типа T, и объект имеющий\n" +
                                    "единственный метод apply. Данный метод надо применить к каждому элементу списка, и вернуть\n" +
                                    "новый список значений типа P, при этом типы T и P могут совпадать, а могут не совпадать.\n" +
                                    "Используйте разработанный метод следующим образом:\n" +
                                    "1. Передайте в метод список со значениями:“qwerty”, “asdfg”, “zx”, а получите список чисел,\n" +
                                    "где каждое число соответствует длине каждой строки.\n" +
                                    "2. Передайте в метод список со значениями: 1,-3,7, а получите список в котором все\n" +
                                    "отрицательные числа стали положительными, а положительные остались без изменений\n" +
                                    "3. Передайте в метод список состоящий из массивов целых чисел, а получите список в\n" +
                                    "котором будут только максимальные значения каждого из исходных массивов\n");

                            System.out.println("\n1. Строки -> длины строк:");
                            // 1. Строка -> её длина
                            List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
                            List<Integer> lengths = Functionn.transform(strings, s -> s.length());
                            System.out.println("Исходные строки: " + strings);
                            System.out.println("Длины строк: " + lengths);

                            // 2. Числа -> абсолютные значения
                            System.out.println("\n2. Числа -> абсолютные значения:");
                            List<Integer> numbers = Arrays.asList(1, -3, 7);
                            List<Integer> absoluteValues = Functionn.transform(numbers, n -> Math.abs(n));
                            System.out.println("Исходные числа: " + numbers);
                            System.out.println("Абсолютные значения: " + absoluteValues);

                            // 3. Массивы чисел -> максимальные значения
                            System.out.println("\n3. Массивы чисел -> максимальные значения:");
                            List<int[]> arrays = Arrays.asList(
                                    new int[]{98, 6, 2},
                                    new int[]{78, -9, 0},
                                    new int[]{10, 8, -11}
                            );
                            List<Integer> maxValues = Functionn.transform(arrays, arr -> {
                                int max = arr[0];
                                for (int num : arr) {
                                    if (num > max) max = num;
                                }
                                return max;
                            });
                            System.out.println("Исходные массивы: " + Arrays.deepToString(arrays.toArray()));
                            System.out.println("Максимальные значения: " + maxValues);
                            break;
                        }
                        case 2:{
                            System.out.println("\nФильтр.\n" +
                                    "Разработайте такой метод, который будет принимать список значений типа T и объект имеющий\n" +
                                    "единственный метод test (принимает T и возвращает boolean). Верните новый список типа T, из\n" +
                                    "которого удалены все значения не прошедшие проверку условием.\n" +
                                    "Используйте разработанный метод следующим образом:\n" +
                                    "1. Передайте в метод список со значениями: “qwerty”, “asdfg”, “zx”, и отфильтруйте все\n" +
                                    "строки имеющие менее трех символов\n" +
                                    "2. Передайте в метод список со значениями: 1,-3,7, и отфильтруйте все положительные\n" +
                                    "элементы\n" +
                                    "3. Передайте в метод список состоящий из массивов целых чисел, а получите список в\n" +
                                    "котором будут только те массивы, в которых нет ни одного положительного элемента");
                            // 1. Фильтрация строк по длине
                            System.out.println("\n1. Фильтрация строк (длина >= 3):");
                            List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
                            List<String> filteredStrings = Filter.filter(strings, s -> s.length() >= 3);
                            System.out.println("Исходный список: " + strings);
                            System.out.println("Отфильтрованный список: " + filteredStrings);

                            // 2. Фильтрация положительных чисел
                            System.out.println("\n2. Фильтрация положительных чисел:");
                            List<Integer> numbers = Arrays.asList(1, -3, 7);
                            List<Integer> filteredNumbers = Filter.filter(numbers, n -> n > 0);
                            System.out.println("Исходный список: " + numbers);
                            System.out.println("Отфильтрованный список: " + filteredNumbers);

                            // 3. Фильтрация массивов без положительных элементов
                            System.out.println("\n3. Фильтрация массивов без положительных элементов:");
                            List<int[]> arrays = Arrays.asList(
                                    new int[]{-1, -5, -3},
                                    new int[]{-2, 8, 0},
                                    new int[]{-10, -2, -7}
                            );

                            List<int[]> filteredArrays = Filter.filter(arrays, arr -> {
                                for (int num : arr) {
                                    if (num > 0) {
                                        return false;
                                    }
                                }
                                return true;
                            });

                            System.out.print("Исходные массивы: ");
                            for (int[] arr : arrays) {
                                System.out.print(Arrays.toString(arr) + " ");
                            }
                            System.out.println();

                            System.out.print("Отфильтрованные массивы: ");
                            for (int[] arr : filteredArrays) {
                                System.out.print(Arrays.toString(arr) + " ");
                            }
                            break;
                        }
                        case 3:{
                            System.out.println("\nСокращение.\n" +
                                    "Разработайте такой метод, который будет принимать список значений типа T и способ с помощью\n" +
                                    "которого список значений можно свести к одному значению типа T, которое и возвращается из\n" +
                                    "метода.\n" +
                                    "Используйте разработанный метод следующим образом:\n" +
                                    "1. Передайте в метод список со значениями: “qwerty”, “asdfg”, “zx”, и сформируйте одну\n" +
                                    "большую строку, которая состоит из всех строк исходного списка.\n" +
                                    "2. Передайте в метод список со значениями: 1,-3,7, и верните сумму всех значений исходного\n" +
                                    "списка.\n" +
                                    "3. Имеется список, состоящий из списков целых чисел, получите общеe количество\n" +
                                    "элементов во всех списках. Подсказка: решить задачу можно в одно действие или\n" +
                                    "последовательно использовать методы из 3.3.1 и 3.3.3.\n" +
                                    "Далее необходимо изменить разработанный метод таким образом, чтобы данный метод\n" +
                                    "гарантированно не возвращал null и не выбрасывал ошибок в том случае, если исходный список\n" +
                                    "пуст.");
                            // 1.Объединение строк
                            System.out.println("\n1. Объединение строк:");
                            List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
                            String concatenated = Reduction.reduce(strings, (s1, s2) -> s1 + s2, "");
                            System.out.println("Исходный список: " + strings);
                            System.out.println("Результат конкатенации: " + concatenated);

                            // 2. Сумма чисел
                            System.out.println("\n2. Сумма чисел:");
                            List<Integer> numbers = Arrays.asList(1, -3, 7);
                            Integer sum = Reduction.reduce(numbers, (a, b) -> a + b, 0);
                            System.out.println("Исходный список: " + numbers);
                            System.out.println("Сумма: " + sum);

                            // 3. Общее количество элементов во вложенных списках
                            System.out.println("\n3. Общее количество элементов во вложенных списках:");
                            List<List<Integer>> listOfLists = Arrays.asList(
                                    Arrays.asList(10, -67, 0),
                                    Arrays.asList(12, 8),
                                    Arrays.asList(812, 132, 42, 9)
                            );
                            Integer totalCount1 = Reduction.reduce(listOfLists,
                                    (list1, list2) -> {
                                        List<Integer> combined = new ArrayList<>(list1);
                                        combined.addAll(list2);
                                        return combined;
                                    },
                                    new ArrayList<Integer>()
                            ).size();
                            System.out.println("Исходный список списков: " + listOfLists);
                            System.out.println("Общее количество элементов: " + totalCount1);
                            break;
                        }
                        case 4:{
                            System.out.println("\nКоллекционирование.\n" +
                                    "Разработайте такой метод, который будет возвращать коллекцию типа P со значениями типа T.\n" +
                                    "Данный метод будет принимать:\n" +
                                    "1. Список исходных значений\n" +
                                    "2. Способ создания результирующей коллекции\n" +
                                    "3. Способ передачи значений исходного списка в результирующую коллекцию.\n" +
                                    "Используйте разработанный метод следующим образом:\n" +
                                    "1. Передайте в метод список со значениями: 1,-3,7, и верните их разбитыми на два\n" +
                                    "подсписка, в одном из которых будут только положительные числа, а в другом только\n" +
                                    "отрицательные.\n" +
                                    "2. Передайте в метод список со значениями: “qwerty”, “asdfg”, “zx”, “qw” и верните их\n" +
                                    "разбитыми на подсписки таким образом, чтобы в любом подсписке были строки только\n" +
                                    "одинаковой длины\n" +
                                    "3. Передайте в метод список со значениями: “qwerty”, “asdfg”, “qwerty”, “qw” и верните набор\n" +
                                    "такого вида, который не может содержать одинаковые объекты.");
                            // 1. Разбиение на положительные и отрицательные числа
                            System.out.println("\n1. Разбиение чисел на положительные и отрицательные:");
                            List<Integer> numbers = Arrays.asList(1, -3, 7, -2, 0, 5);

                            Map<String, List<Integer>> originalList = Collection.collect(
                                    numbers,
                                    () -> {
                                        Map<String, List<Integer>> map = new HashMap<>();
                                        map.put("positive", new ArrayList<>());  // Список для положительных чисел
                                        map.put("negative", new ArrayList<>());  // Список для отрицательных чисел
                                        return map;
                                    },
                                    (map, number) -> {
                                        if (number >= 0) {
                                            map.get("positive").add(number);
                                        } else {
                                            map.get("negative").add(number);
                                        }
                                    }
                            );

                            System.out.println("Изначальный список: " + numbers);
                            System.out.println("Положительные: " + originalList.get("positive"));
                            System.out.println("Отрицательные: " + originalList.get("negative"));

                            // 2. Группировка строк по длине
                            System.out.println("\n2. Группировка строк по длине:");
                            List<String> strings = Arrays.asList("qwerty", "asdfg", "zx", "qw");

                            Map<Integer, List<String>> groupLength = Collection.collect(
                                    strings,
                                    HashMap::new,
                                    (map, str) -> {
                                        int length = str.length();
                                        map.computeIfAbsent(length, k -> new ArrayList<>()).add(str); // computeIfAbsent: Если ключ (длина) уже существует - возвращает существующий список
                                    }                                                                         // - Если ключа нет - создает новый ArrayList и связывает с этим ключом
                                                                                                             // - Затем добавляет строку в полученный список

                            );

                            System.out.println("Исходный список: " + strings);
                            System.out.println("Коллекции по длинам: " + groupLength);

                            // 3. Уникальные строки (Set)
                            System.out.println("\n3. Уникальные строки:");
                            List<String> originalStrings = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");

                            Set<String> newStrings = Collection.collect(
                                    originalStrings,
                                    HashSet::new,
                                    (set, element) -> set.add(element)
                            );

                            System.out.println("Исходный список: " + originalStrings);
                            System.out.println("Уникальные строки: " + newStrings);

                            break;
                        }
                        case 0: {
                            System.out.println("Выход из программы");
                            return;
                        }
                        default:
                            System.out.println("Неверный выбор, попробуйте снова");
                    }

                    break;
                }
                case 0: {
                    System.out.println("Выход из программы");
                    return;
                }
                default:
                    System.out.println("Неверный выбор, попробуйте снова");
            }
        }
    }
}
