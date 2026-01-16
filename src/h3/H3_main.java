package h3;

public class H3_main {

    public static void main(String[] args) {
        int[] a = {5, 8, 3, 1, 7, 2, 9, 4, 6};
        int[] s = mergeSort(a);
        for (int i = 0; i < s.length; i++) {
            System.out.print(s[i]);
            if (i < s.length - 1) System.out.print(" ");
        }
        System.out.println();
    }

    public static int[] mergeSort(int[] a) {
        if (a.length <= 1) {
            return a;
        }

        int mid = a.length / 2;

        int[] left = new int[mid];
        int[] right = new int[a.length - mid];

        for (int i = 0; i < mid; i++) {
            left[i] = a[i];
        }
        for (int i = mid; i < a.length; i++) {
            right[i - mid] = a[i];
        }

        left = mergeSort(left);
        right = mergeSort(right);

        return merge(left, right);
    }

    public static int[] merge(int[] left, int[] right) {
        int[] out = new int[left.length + right.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                out[k] = left[i];
                i++;
            } else {
                out[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < left.length) {
            out[k] = left[i];
            i++;
            k++;
        }

        while (j < right.length) {
            out[k] = right[j];
            j++;
            k++;
        }

        return out;
    }
}
