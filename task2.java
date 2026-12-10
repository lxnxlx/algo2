import java.util.ArrayList;
import java.util.Arrays;

public class task2 {
    public static void main(String[] args) {
        double[] a = {0.81, 0.21, 0.41, 0.01};
        double[] b = {0.50, 0.49, 0.99};

        double[] resultA = sort(a);
        double[] resultB = sort(b);

        System.out.println(Arrays.toString(resultA));
        System.out.println(Arrays.toString(resultB));

        System.out.println(Arrays.equals(
            resultA, new double[]{0.01, 0.21, 0.41, 0.81}
        ));
        System.out.println(Arrays.equals(
            resultB, new double[]{0.49, 0.50, 0.99}
        ));
    }

    public static double[] sort(double[] arr) {
        int n = arr.length;
        ArrayList<ArrayList<Double>> buckets = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            buckets.add(new ArrayList<>());
        }

        // Распределяем числа по блокам.
        for (double num : arr) {
            int index = (int) (num * n);
            buckets.get(index).add(num);
        }

        // Сортируем каждый блок вставками.
        for (ArrayList<Double> bucket : buckets) {
            for (int i = 1; i < bucket.size(); i++) {
                double current = bucket.get(i);
                int j = i - 1;

                while (j >= 0 && bucket.get(j) > current) {
                    bucket.set(j + 1, bucket.get(j));
                    j--;
                }

                bucket.set(j + 1, current);
            }
        }

        // Объединяем блоки.
        double[] result = new double[n];
        int position = 0;

        for (ArrayList<Double> bucket : buckets) {
            for (double num : bucket) {
                result[position] = num;
                position++;
            }
        }

        return result;
    }
}
