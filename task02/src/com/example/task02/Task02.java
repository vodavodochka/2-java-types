package com.example.task02;

public class Task02 {

    public static String solution(String input) {

        long a = Long.parseLong(input);
        if (a >= -128 && a <=127) {
            return "byte";
        }
        if (a >= -32768 && a <= 32767) {
            return "short";
        }
        if (a >= -2147483648 && a <= 2147483647) {
            return "int";
        }
        return "long";
    }

    public static void main(String[] args) {
        // Здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:
        /*
        String result = solution("12345");
        System.out.println(result);
         */
    }

}
