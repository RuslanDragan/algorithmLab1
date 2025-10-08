import java.util.Arrays;

public class InsertionSort {

    public static void insertionSort(int[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }
        int n = arr.length;
        // Починаємо з другого елемента (індекс 1),
        // оскільки перший елемент вже є "відсортованою" частиною
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;


            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        // Ваш масив даних (Варіант 11 з документа)
        int[] arrayToSort = {47, 50, 61, 41, 53, 12, 68, 63, 3};

        // Виводимо оригінальний масив
        System.out.println("Оригінальний масив: " + Arrays.toString(arrayToSort));

        // Викликаємо метод сортування
        insertionSort(arrayToSort);

        // Виводимо відсортований масив
        System.out.println("Відсортований масив: " + Arrays.toString(arrayToSort));
    }
}