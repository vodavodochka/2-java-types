package com.example.task10;

public class Task10 {

    public static boolean compare(float a, float b, int precision) {

        if (Float.isNaN(a) && Float.isNaN(b))
        {
            return true;
        }
        if (Float.isInfinite(a) && a > 0 && Float.isInfinite(b) && b > 0) {
            return true;
        }
        if (Float.isInfinite(a) && a < 0 && Float.isInfinite(b) && b < 0) {
            return true;
        }
        if (Math.abs(a-b) < 1.0/ (Math.pow(10, precision)))
        {
            return true;
        }
        
        return false;

    }

    public static void main(String[] args) {
        float a = 0.3f;
        float b = 0.4f;
        float sum = a + b;
        float c = 0.7f;

        boolean result = compare(sum, c, 2);
        System.out.println(result);

    }

}
