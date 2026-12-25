
import java.util.Arrays;

class Main {
    public static void main(String[] args) {

        int arr[] = {100, 20, 3, 3, 13, 45, 13, 45};

        // 1. Find maximum and second maximum
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > max) {
                smax = max;
                max = arr[i];
            }
            else if (arr[i] > smax && arr[i] < max) {
                smax = arr[i];
            }
        }

        System.out.println("Maximum: " + max);
        System.out.println("Second Maximum: " + smax);


        // 2. Linear Search
        int key = 13;
        boolean flag = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                flag = true;
                System.out.println("Element found at index: " + i);
                break;
            }
        }

        if (!flag) {
            System.out.println("Element not found");
        }


        // 3. Reverse Array
        int rev[] = Arrays.copyOf(arr, arr.length);

        int start = 0;
        int end = rev.length - 1;

        while (start < end) {
            int temp = rev[start];
            rev[start] = rev[end];
            rev[end] = temp;

            start++;
            end--;
        }

        System.out.println("Reversed: " + Arrays.toString(rev));


        // 4. Sort Array in Ascending Order
        int sorted[] = Arrays.copyOf(arr, arr.length);

        for (int i = 0; i < sorted.length; i++) {
            for (int j = i + 1; j < sorted.length; j++) {

                if (sorted[i] > sorted[j]) {
                    int temp = sorted[i];
                    sorted[i] = sorted[j];
                    sorted[j] = temp;
                }
            }
        }

        System.out.println("Sorted: " + Arrays.toString(sorted));


        // 5. Print Duplicate Elements
        System.out.print("Duplicate elements: ");

        for (int i = 0; i < sorted.length - 1; i++) {
            if (sorted[i] == sorted[i + 1]) {

                if (i == 0 || sorted[i] != sorted[i - 1]) {
                    System.out.print(sorted[i] + " ");
                }
            }
        }

        System.out.println();


        // 6. Count Frequency of Each Element
        boolean visited[] = new boolean[sorted.length];

        for (int i = 0; i < sorted.length; i++) {

            if (visited[i]) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < sorted.length; j++) {
                if (sorted[i] == sorted[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(sorted[i] + " : " + count);
        }


        // 7. Print Unique Elements
        System.out.print("Unique elements: ");

        for (int i = 0; i < sorted.length; i++) {

            boolean duplicate = false;

            for (int j = 0; j < i; j++) {
                if (sorted[i] == sorted[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                System.out.print(sorted[i] + " ");
            }
        }

        System.out.println();


        // 8. Check Palindrome
        boolean palindrome = true;

        start = 0;
        end = arr.length - 1;

        while (start < end) {

            if (arr[start] != arr[end]) {
                palindrome = false;
                break;
            }

            start++;
            end--;
        }

        if (palindrome) {
            System.out.println("Array is palindrome");
        }
        else {
            System.out.println("Array is not palindrome");
        }

        //moving the 0 one side
        int arr1[]={12,0,122,0,45,0,0,455,5667};
        int index =0;
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]!=0){
                arr1[index]=arr1[i];
                index++;
            }
        }
        while(index<arr1.length){
            arr1[index]=0;
            index++;
        }
        System.out.println(Arrays.toString(arr1));



        ///array rotation by one position
        System.out.println(Arrays.toString(arr));
        int temp=arr[0];
        for(int i=0;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }
        arr[arr.length-1]=temp;
        System.out.println(Arrays.toString(arr));

        //arrays rotation by k position
  System.out.println(Arrays.toString(arr));
        
        
    }
}
