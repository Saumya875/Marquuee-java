public class rotatearray {
    public static void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int i = 1;
        int j = 3;
        swap(arr, i, j);
        System.out.println(arr[i] + ", " + arr[j]);
    }
}