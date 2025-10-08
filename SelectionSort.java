import java.util.Arrays;

public class SelectionSort {

    public static void selectionSort(int[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }
        int n = arr.length;
        // Проходимо по масиву n-1 раз
        for (int i = 0; i < n - 1; i++) {
            // Знаходимо індекс мінімального елемента в невідсортованій частині
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Міняємо місцями знайдений мінімальний елемент з першим елементом
            // невідсортованої частини
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {

        int[] arrayToSort = {47, 50, 61, 41, 53, 12, 68, 63, 3};

        // Виводимо оригінальний масив
        System.out.println("Оригінальний масив: " + Arrays.toString(arrayToSort));

        // Викликаємо метод сортування
        selectionSort(arrayToSort);

        // Виводимо відсортований масив
        System.out.println("Відсортований масив: " + Arrays.toString(arrayToSort));
    }
}