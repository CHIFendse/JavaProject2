package task_n2;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ArrayPI {
    static StringBuilder sb1 = new StringBuilder();
    static StringBuilder sb2 = new StringBuilder();
    static int cntFlag = 0;
    static int size = 0;
    static long mat1[][] = new long[size][size];
    static long mat2[][] = new long[size][size];

    static ArrayPI createSize() {
        ArrayPI res = null;
        try {
            Scanner scan_size = new Scanner(System.in);
            System.out.println("Введите размер матрицы NxN: ");
            size = scan_size.nextInt();
            if (size<=0){
                System.out.println("Это число либо слишком маленькое");
                createSize();
            }
            res = new ArrayPI();
            long mat1[][] = new long[size][size];
            long mat2[][] = new long[size][size];
            res.mat1 = mat1;
            res.mat2 = mat2;
        } catch (Exception e) {
            System.out.println("Вы ввели не число, либо это число слишком велико");
            createSize();
        }
        return res;
    }
    public static void filling(){
        Scanner scan = new Scanner(System.in);
        createSize();
        try {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    System.out.println("Введите " +(j+1)+"-ое число для " + (i + 1) + "-ой строки первой матрицы: ");
                    mat1[i][j] = scan.nextInt();
                }
            }
            cntFlag+=1;
        } catch (Exception e) {
            System.out.println("Вы ввели не число, либо это число слишком велико! Попробуйте еще раз:");
            cntFlag=0;
            filling();
        }
        System.out.println("Ваша первая матрица:");
        sb1.append("[");
        for (long[] i:mat1){
            sb1.append("[");
            for (long j: i){
                System.out.print(j+" ");
                sb1.append(j+" ");
            }
            sb1.append("]");
            System.out.println();
        }
        sb1.append("]");
        System.out.println();
        try {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    System.out.println("Введите "+(j+1)+"-ое число для " + (i + 1) + "-ой строки второй матрицы: ");
                    mat2[i][j] = scan.nextInt();
                }
            }
            cntFlag+=1;
        } catch (Exception e) {
            System.out.println("Вы ввели не число, либо это число слишком велико! Попробуйте еще раз:");
            cntFlag=0;
            filling();
        }
        System.out.println("Ваша вторая матрица:");
        sb2.append("[");
        for (long[] i:mat2){
            sb2.append("[");
            for (long j: i){
                System.out.print(j+" ");
                sb2.append(j+" ");
            }
            sb2.append("]");
            System.out.println();
        } sb2.append("]");
    PostgreSQL2.DataWriteDown(sb1.toString(),sb2.toString());
    Task_n2.start();
    }
}
