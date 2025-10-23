package task_n3;

import java.util.Scanner;
import java.util.Arrays;

public class ArrayPI {
    static int size;
    static long[] arr;
    static boolean flag = false;
    static ArrayPI setSize() {
        ArrayPI res = null;
        try {
            Scanner scan = new Scanner(System.in);
            System.out.println("Введите желаемую длину массива:");
            res = new ArrayPI();
            res.size = scan.nextInt();
            if (res.size<=0){
                System.out.println("Это число слишком мало! Попробуйте еще:");
                mas();
            }
            res.arr = new long[size];
        } catch (Exception e) {
            System.out.println("Вы ввели не число, либо ваше число слишком велико! Попробуйте еще:");
            mas();
        }
        return res;
    }

    public static void mas() {Scanner sc = new Scanner(System.in);
        setSize();
        try {
            for (int i = 0; i < size; i++) {
                System.out.println("Введите " + (i+1) + " число массива: ");
                arr[i] = sc.nextInt();
            }
            System.out.println(Arrays.toString(arr));
            flag = true;
        } catch (Exception e) {
            System.out.println("Вы ввели не число, либо это число слишком велико! Попробуйте еще:");
            flag=false;
            mas();
        }
        PostgreSQL3.DataWriteDown(Arrays.toString(arr));
        Task_n3.start();
    }
}
