import java.util.Arrays;

public class task3 {
    public static void main(String[] args) {
        int[] a = {18, 65, 4, 65, 32};
        int[] b = {0, 120, 7, 7};

        countingSort(a);
        countingSort(b);

        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));

        System.out.println(Arrays.equals(
            a, new int[]{4, 18, 32, 65, 65}
        ));
        System.out.println(Arrays.equals(
            b, new int[]{0, 7, 7, 120}
        ));
    }

    public static void countingSort(int[] arr) {
        int[] count = new int[121];

        // Подсчитываем количество каждого возраста.
        for (int age : arr) {
            count[age]++;
        }

        // Записываем возраста по возрастанию.
        int index = 0;

        for (int age = 0; age < count.length; age++) {
            for (int i = 0; i < count[age]; i++) {
                arr[index] = age;
                index++;
            }
        }
    }
}
