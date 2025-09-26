package Lab0;

import java.util.*;

public class TimSort {

    static int MIN_RUN = 4;

    // Insertion Sort for small runs
    static void insertionSort(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= left && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        System.out.println("Insertion sorted run: " + Arrays.toString(Arrays.copyOfRange(arr, left, right+1)));
    }

    // Merge function
    static void merge(int[] arr, int l, int m, int r) {
        int len1 = m - l + 1, len2 = r - m;
        int[] left = new int[len1];
        int[] right = new int[len2];

        for (int x = 0; x < len1; x++) left[x] = arr[l + x];
        for (int x = 0; x < len2; x++) right[x] = arr[m + 1 + x];

        int i = 0, j = 0, k = l;
        while (i < len1 && j < len2) {
            if (left[i] <= right[j]) arr[k++] = left[i++];
            else arr[k++] = right[j++];
        }
        while (i < len1) arr[k++] = left[i++];
        while (j < len2) arr[k++] = right[j++];
    }

    // TimSort main function
    static void timSort(int[] arr, int n) {
        // Step 1: Sort small runs with insertion sort
        for (int i = 0; i < n; i += MIN_RUN) {
            int right = Math.min((i + MIN_RUN - 1), (n - 1));
            insertionSort(arr, i, right);
        }

        // Step 2: Merge runs
        for (int size = MIN_RUN; size < n; size = 2 * size) {
            for (int left = 0; left < n; left += 2 * size) {
                int mid = left + size - 1;
                int right = Math.min((left + 2 * size - 1), (n - 1));
                if (mid < right) {
                    merge(arr, left, mid, right);
                    System.out.println("Merged: " + Arrays.toString(arr));
                }
            }
        }
    }

    // Binary Search
    static int binarySearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            System.out.println("low=" + low + ", mid=" + mid + ", high=" + high);
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // Main function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        // TimSort
        System.out.println("\nOriginal array: " + Arrays.toString(arr));
        timSort(arr, n);
        System.out.println("\nFinal sorted array: " + Arrays.toString(arr));

        // Binary Search
        System.out.print("\nEnter element to search: ");
        int target = sc.nextInt();
        int result = binarySearch(arr, target);
        if (result != -1) System.out.println("Element found at index " + result);
        else System.out.println("Element not found.");
    }
}

