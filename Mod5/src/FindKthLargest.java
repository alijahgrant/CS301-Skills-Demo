import java.util.*;

public class FindKthLargest {
    private static final Random RAND = new Random();

    public static void main(String[] args) {
        int[] a = {3, 2, 1, 5, 6, 4};
        int k = 2;
        System.out.println(k + "th largest: " + kLarge(a, k));
    }

    public static int kLarge(int[] a, int k) throws IllegalArgumentException {
        if (a == null || a.length == 0 || k < 1 || k > a.length) {
            throw new IllegalArgumentException("Invalid array or k");
        }

        return quickSelect(a, 0, a.length - 1, a.length - k);
    }

    private static int quickSelect(int[] a, int left, int right, int targetIndex) {
        while (left <= right) {
            int pivotIndex = partition(a, left, right);
            if (pivotIndex == targetIndex) {
                return a[pivotIndex];
            } else if (pivotIndex < targetIndex) {
                left = pivotIndex + 1;
            } else {
                right = pivotIndex - 1;
            }
        }
        return -1;
    }

    private static int partition(int[] a, int left, int right) {

        int randomIndex = left + RAND.nextInt(right - left + 1);
        swap(a, randomIndex, right);

        int pivot = a[right];
        int storeIndex = left;

        for (int i = left; i < right; i++) {
            if (a[i] < pivot) {
                swap(a, i, storeIndex);
                storeIndex++;
            }
        }
        swap(a, storeIndex, right);
        return storeIndex;
    }

    private static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
