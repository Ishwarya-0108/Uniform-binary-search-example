public class UniformBinarySearchExample {

    // Function to perform uniform binary search
    static int uniformBinarySearch(int[] arr, int key) {
        int n = arr.length;

        // Pre-calculate step size
        int step = n / 2;
        int index = step;

        while (step > 0) {
            if (index >= n) {
                index -= step;
            }

            if (arr[index] == key) {
                return index;
            } else if (arr[index] < key) {
                index += step;
            } else {
                index -= step;
            }

            step = step / 2; // reduce step uniformly
        }

        return -1; // key not found
    }

    public static void main(String[] args) {
        int[] arr = {5, 10, 15, 20, 25, 30, 35, 40};
        int key = 25;

        int result = uniformBinarySearch(arr, key);

        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found");
        }
    }
}
