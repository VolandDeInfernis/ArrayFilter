package org.ArrayFilter;

public class Main {

    public interface Filter<T> {
        T apply(T o);
    }

    public static <T> T[] filter(T[] array, Filter<T> filter) {
        @SuppressWarnings("unchecked")
        T[] result = (T[]) java.lang.reflect.Array.newInstance(
                array.getClass().getComponentType(),
                array.length
        );

        for (int i = 0; i < array.length; i++) {
            result[i] = filter.apply(array[i]);
        }

        return result;
    }

    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4, 5};

        Filter<Integer> doubleFilter = new Filter<Integer>() {
            @Override
            public Integer apply(Integer o) {
                return o * 2;
            }
        };

        Integer[] doubledNumbers = filter(numbers, doubleFilter);
        System.out.println("Удвоенные числа: " + java.util.Arrays.toString(doubledNumbers));

        String[] words = {"hello", "world", "java"};

        Filter<String> uppercaseFilter = new Filter<String>() {
            @Override
            public String apply(String o) {
                return o.toUpperCase();
            }
        };

        String[] uppercaseWords = filter(words, uppercaseFilter);
        System.out.println("Слова в верхнем регистре: " + java.util.Arrays.toString(uppercaseWords));
    }
}