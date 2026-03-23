import java.util.Arrays;

public class MergeSortVisualizer {

    static final int MAX_DEPTH = 10; 
    // Increased cell width slightly for cleaner spacing
    static final int CELL_WIDTH = 10; 
    
    static String[] splitLevels = new String[MAX_DEPTH];
    static String[] mergeLevels = new String[MAX_DEPTH];
    static int maxDepthReached = 0;

    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        
        Arrays.fill(splitLevels, "");
        Arrays.fill(mergeLevels, "");

        System.out.println("Original Array: " + Arrays.toString(arr));
        
        mergeSort(arr, 0, arr.length, 0);

        System.out.println("\n--- Splitting Phase ---");
        for (int i = 0; i <= maxDepthReached; i++) {
            System.out.println(splitLevels[i]);
            if (i < maxDepthReached) System.out.println(); 
        }

        System.out.println("\n--- Merging Phase ---");
        for (int i = maxDepthReached; i >= 0; i--) {
            System.out.println(mergeLevels[i]);
            if (i > 0) System.out.println();
        }
        
        System.out.println("\nSorted Array: " + Arrays.toString(arr));
    }

    public static void mergeSort(int[] arr, int start, int end, int depth) {
        // START OUTPUT VISUALS
        maxDepthReached = Math.max(maxDepthReached, depth);
        
        int[] currentSegment = Arrays.copyOfRange(arr, start, end);
        placeString(splitLevels, depth, start, end, Arrays.toString(currentSegment));

        // Base case: length 1
        if (end - start <= 1) {
            for (int d = depth + 1; d < MAX_DEPTH; d++) {
                placeString(splitLevels, d, start, end, Arrays.toString(currentSegment));
            }
            for (int d = depth; d < MAX_DEPTH; d++) {
                placeString(mergeLevels, d, start, end, Arrays.toString(currentSegment));
            }
            return;
        }
        // END OUTPUT VISUALS

        // START MERGE SORT
        int mid = (end + start) / 2;

        mergeSort(arr, start, mid, depth + 1);
        mergeSort(arr, mid, end, depth + 1);

        merge(arr, start, mid, end, depth);
        // END MERGE SORT
    }

    public static void merge(int[] arr, int start, int mid, int end, int depth) {
        // START MERGING
        int[] left = Arrays.copyOfRange(arr, start, mid);
        int[] right = Arrays.copyOfRange(arr, mid, end);
        
        int i = 0, j = 0, k = start;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                arr[k] = left[i];
                i++;
            } else {
                arr[k] = right[j];
                j++;
            }
            k++;
        }
        while (i < left.length){ 
            arr[k] = left[i];
            k++; i++;
        }
        while (j < right.length){ 
            arr[k] = right[j];
            k++; j++;
        }
        // END MERGING

        int[] mergedSegment = Arrays.copyOfRange(arr, start, end);
        placeString(mergeLevels, depth, start, end, Arrays.toString(mergedSegment));
    }

    private static void placeString(String[] levels, int depth, int start, int end, String text) {
        int center = (start + end) * CELL_WIDTH / 2;
        int textStart = Math.max(0, center - text.length() / 2);
        
        StringBuilder sb = new StringBuilder(levels[depth]);
        
        while (sb.length() < textStart + text.length()) {
            sb.append(" ");
        }
        
        sb.replace(textStart, textStart + text.length(), text);
        levels[depth] = sb.toString();
    }
}