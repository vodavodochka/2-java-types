package com.example.task07;

public class Task07 {

    public static int solution(int n, int m, int k) {

        long kn = n - n % k;
        long km = m - m % k;
        long kk = (long) k * k;
        return (int)(kn * km / kk);
    }

    public static void main(String[] args) {
        // Здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:
        /*
        int result = solution(10, 20, 5);
        System.out.println(result);
        */
    }

}
