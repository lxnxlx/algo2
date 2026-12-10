import java.util.Arrays;

public class task1 {
    public static void main(String[] args) {
        int[] a = {120045, 120003, 999999};
        int[] b = {7, 100000, 7};

        System.out.println(Arrays.toString(sort(a)));
        System.out.println(Arrays.toString(sort(b)));
    }

    public static int[] sort(int[] arr) {
        int[] count = new int[1000000];

        for (int num : arr) {
            count[num]++;
        }

        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }

        int[] result = new int[arr.length];

        for (int i = arr.length - 1; i >= 0; i--) {
            int num = arr[i];
            result[count[num] - 1] = num;
            count[num]--;
        }

        return result;
    }
}
