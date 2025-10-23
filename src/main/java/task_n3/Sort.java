package task_n3;

import java.util.Arrays;

public final class Sort extends ArrayPI{
    static long[] arr1;
    static long[] arr2;

    public static void PuzirVoz() {
        try {
            arr1 = Arrays.copyOf(arr, arr.length);
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < (size - i-1); j++) {
                    if (arr1[j] > arr1[j + 1]) {
                        long temp = arr1[j];
                        arr1[j] = arr1[j + 1];
                        arr1[j + 1] = temp;
                    }
                }
            }
            System.out.println(Arrays.toString(arr1));
        } catch (Exception e) {
            System.out.println("Вы не инициализировали массив, сначала инициализируйте его!");
        }

    }

    public static void PuzirYb() {
        try {
            arr2 = Arrays.copyOf(arr, arr.length);
            for (int m = 0; m < size; m++) {
                for (int n = 0; n < (size - m-1); n++) {
                    if (arr2[n] < arr2[n + 1]) {
                        long temp = arr2[n];
                        arr2[n] = arr2[n + 1];
                        arr2[n + 1] = temp;
                    }
                }
            }
            System.out.println(Arrays.toString(arr2));
        } catch (Exception e) {
        System.out.println("Вы не инициализировали массив, сначала инициализируйте его!");
        }
        PostgreSQL3.updateData(Arrays.toString(arr), Arrays.toString(arr1), Arrays.toString(arr2));
    }
}
