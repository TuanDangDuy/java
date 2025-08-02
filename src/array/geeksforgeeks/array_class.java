package array.geeksforgeeks;

import java.util.Arrays;

public class array_class {
    public static void main(String[] args) {

        //Khai báo (declare (V), declaration (N)
        int[] arr1; //Cách thường dùng
        int arr2[]; //Hợp lệ nhưng ít phổ biến

        //Khởi tạo (Initialization)
        int[] arr3 = new int[5]; //int arr[] = new int[size];
        int[] arr4 = {1, 2, 3, 4, 5}; //Khởi tạo trực tiếp

        // Declaration: type[] arrayName;
        // Initialization: arrayName = new type[size];
        // Declaration + Initialization: type[] arrayName = new type[size];
        // With values: type[] arrayName = {value1, value2, ...};

        System.out.println("=== arrayName[index];"); //Truy cập phần tử
        int getValueOfIndex = arr4[1];
        System.out.println(getValueOfIndex);

        System.out.println("=== arrayName[index] = value;"); //Thay đổi giá trị tại vị trí index bằng value
        int[] arr5 = {5, 6, 7, 8, 9, 10};
        arr5[0] = 11;
        System.out.println(Arrays.toString(arr5));

        System.out.println("=== arrayName.length;");
        int lengthArray5 = arr5.length;
        System.out.println(lengthArray5);

        System.out.println("=== Vòng lặp for");
        for (int i = 0; i < lengthArray5; i++) {
            System.out.println(arr5[i]);
        }

        System.out.println("=== Vòng lặp for-each ");
        for (int value : arr5) {
            System.out.println(value);
        }

        System.out.println("=== Sao chép mảng copyOf");
        int[] arr6 = {10, 15, 17, 9, 5};
        int[] copy_arr6 = Arrays.copyOf(arr6, arr6.length);

        arr6[0] = 0;
        copy_arr6[0] = 1;
        System.out.println(Arrays.toString(arr6));
        System.out.println(Arrays.toString(copy_arr6));

        System.out.println("=== Tìm GTLN, GTNN trong mảng");
        int max = Arrays.stream(arr6).max().getAsInt();
        int min = Arrays.stream(arr6).min().getAsInt();

        System.out.println(max);
        System.out.println(min);

        System.out.println("=== Array 2D (matrix)");
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        for (int i = 0; i < matrix.length; i++) {
            System.out.println("Dòng " + i + ": " + Arrays.toString(matrix[i]));
        }

        int value = matrix[1][2];
        System.out.println("Giá trị ở dòng 1 & cột 2 là: " + value);

        System.out.println("=== Các phương thức phổ biến của lớp Arrays");
        System.out.println("=== Sắp xếp mảng");
        int[] unsortedArray = {12, 5, 9, 1, 20, 3, 15, 20};
        Arrays.sort(unsortedArray);
        System.out.println(Arrays.toString(unsortedArray));

        System.out.println("=== binarySearch(array, key)");
        int[] unsortedArray1 = {12, 5, 9, 1, 20, 3, 15, 8};
        Arrays.sort(unsortedArray1); //[1, 3, 5, 8, 9, 12, 15, 20]

        int index = Arrays.binarySearch(unsortedArray1, 3); //Tìm index của giá trị phần tử (tìm index của số 3 trong array)
        System.out.println(index); //1

        System.out.println("=== Sao chép mảng copyOf & copyOfRange");
        int[] arrayToCopy = {10, 15, 17, 9, 5, 100, 200, 50};
        int[] copy_arrayToCopy = Arrays.copyOf(arrayToCopy, arrayToCopy.length);
        int[] copy_arrayToCopyRange = Arrays.copyOfRange(arrayToCopy, 1, 4);

        System.out.println(Arrays.toString(copy_arrayToCopy));
        System.out.println(Arrays.toString(copy_arrayToCopyRange));
    }
}
