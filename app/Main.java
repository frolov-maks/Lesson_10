package app;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void square() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть ціле число: ");
        int x = sc.nextInt();
        int r = x * x;
        System.out.println("Квадрат числа " + x + " дорівнює " + r + "." + "\n");
    }
    public static void cylindr() {
        Scanner sc = new Scanner(System.in);
        Scanner sc2 = new Scanner(System.in);
        System.out.println("Введіть радіус: ");
        double r = sc.nextDouble();
        System.out.println("Введіть висоту: ");
        double h = sc2.nextDouble();
        double v = Math.PI * Math.pow(r,2) * h;
        System.out.println("Об'єм циліндра з радіусом " + r + " і висотою " + h + " дорівнює " + v + "." + "\n");
    }
    public static void sum() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть розмір масиву: ");
        int t = sc.nextInt();
        int [] array = new int[t];
        int s = 0;
        System.out.println("Введіть елементи масиву: ");
        for (int i = 0; i < t; i++) {
            array[i] = sc.nextInt();
            s += array[i];
        }
        System.out.println("Масив чисел: " + Arrays.toString(array));
        System.out.println("Сума всіх елементів масиву дорівнює " + s + "\n");
    }
    public static void reverse() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть рядок: ");
        String w = scanner.nextLine();
        String r = "";
        for (int i = w.length() - 1; i >=0; i--) {
            r += w.charAt(i);
        }
        System.out.println("Рядок в зворотньому порядку: " + r + "\n");
    }
    public static void  fifth() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть a: ");
        double a = sc.nextDouble();
        Scanner sc2 = new Scanner(System.in);
        System.out.println("Введіть b: ");
        double b = sc2.nextDouble();
        double r = Math.pow(a, b);
        System.out.println("Результат " + a + "^" + b + " дорівнює " + r  + "." + "\n");
    }
    public static  void multiString() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть кількість повторень: ");
        int n = scanner.nextInt();
        Scanner scanner2 = new Scanner(System.in);
        System.out.println("Введіть текстовий рядок для повторення: ");
        String s = scanner2.nextLine();
        System.out.println("Результат: ");
        int i = 0;
        while (i < n) {
            System.out.println(s);
            i++;
        }
    }
    public static void main (String args[]) {
        square();
        cylindr();
        sum();
        reverse();
        fifth();
        multiString();
    }
}