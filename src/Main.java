import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // ===================== Задача 1 =====================
        // Сумма, максимум, минимум, среднее выплат авторам контента

        int[] inputArray1 = {12000, 8500, 15300, 9900, 21000};
        float[] outputArray1 = new float[4]; // [сумма, максимум, минимум, среднее]

        int sum1 = 0;
        int max1 = inputArray1[0];
        int min1 = inputArray1[0];

        for (int payment : inputArray1) {
            sum1 += payment;
            if (payment > max1) {
                max1 = payment;
            }
            if (payment < min1) {
                min1 = payment;
            }
        }

        float average1 = 0;
        for (int payment : inputArray1) {
            average1 += payment;
        }
        average1 = average1 / inputArray1.length;

        outputArray1[0] = sum1;
        outputArray1[1] = max1;
        outputArray1[2] = min1;
        outputArray1[3] = average1;

        System.out.println("Задача 1");
        System.out.println("inputArray1: " + Arrays.toString(inputArray1));
        System.out.println("outputArray1: " + Arrays.toString(outputArray1));
        System.out.println();


        // ===================== Задача 2 =====================
        // Налог 13% с каждой выплаты сотрудникам

        int[] inputArray2 = {30000, 45000, 52000, 28000, 61000};
        float[] outputArray2 = new float[inputArray2.length];

        int index2 = 0;
        for (int payment : inputArray2) {
            outputArray2[index2] = payment * 0.13f;
            index2++;
        }

        System.out.println("Задача 2");
        System.out.println("inputArray2: " + Arrays.toString(inputArray2));
        System.out.println("outputArray2: " + Arrays.toString(outputArray2));
        System.out.println();


        // ===================== Задача 3 =====================
        // Бонусы выше 5000 ₽ — флаги true/false

        int[] inputArray3 = {4500, 6200, 5000, 7800, 3000};
        boolean[] outputArray3 = new boolean[inputArray3.length];

        int index3 = 0;
        for (int bonus : inputArray3) {
            outputArray3[index3] = bonus > 5000;
            index3++;
        }

        System.out.println("Задача 3");
        System.out.println("inputArray3: " + Arrays.toString(inputArray3));
        System.out.println("outputArray3: " + Arrays.toString(outputArray3));
        System.out.println();


        // ===================== Задача 4 =====================
        // Проверка просрочек по кредитному счету

        int[] inputArray4 = {1000, 500, 200, -300, 800};
        boolean[] outputArray4 = new boolean[1];

        boolean noOverdue = true;
        for (int balance : inputArray4) {
            if (balance < 0) {
                noOverdue = false;
                break; // прерываем цикл при первом отрицательном значении
            }
        }
        outputArray4[0] = noOverdue;

        System.out.println("Задача 4");
        System.out.println("inputArray4: " + Arrays.toString(inputArray4));
        System.out.println("outputArray4: " + Arrays.toString(outputArray4));
        System.out.println();


        // ===================== Задача 5 =====================
        // Количество рентабельных месяцев (прибыль > 0)

        int[] inputArray5 = {15000, -2000, 8000, 0, 4000};
        int[] outputArray5 = new int[1];

        int profitableMonths = 0;
        for (int profit : inputArray5) {
            if (profit > 0) {
                profitableMonths++;
            }
        }
        outputArray5[0] = profitableMonths;

        System.out.println("Задача 5");
        System.out.println("inputArray5: " + Arrays.toString(inputArray5));
        System.out.println("outputArray5: " + Arrays.toString(outputArray5));
    }
}