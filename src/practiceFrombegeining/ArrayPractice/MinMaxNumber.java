package practiceFrombegeining.ArrayPractice;

import java.awt.*;
import java.util.Arrays;

public class MinMaxNumber {
    static void main() {
        int[] arr = {10, 25, 30, 40, 40, 50 , 60};

        System.out.println(STR."smallest number in the array \{minNUmber(arr)}");
        System.out.println( STR."largest number in the array \{maxNUmber(arr)}");
        System.out.println(STR."sum of  numbers in the array \{sum(arr)}");
        System.out.println(STR."reversed numbers in the array \{Arrays.toString(reversedArray(arr))} ");
        System.out.println(STR."second max element in the Array is \{secondMac(arr)}");
        System.out.println("is sorted "+ isSorted(arr));
        countEvenandOdd(arr);
        System.out.println(STR."reversed numbers in the array \{Arrays.toString(removeDEFAA(arr))} ");
        frequencyCount(arr);

    }
    static int minNUmber(int []array ) {
        int smallest=array[0];
        for (int i =0 ; i<array.length; i++){
            if (array[i]<smallest){
                smallest=array[i];
            }
        }
        return smallest;
    }
    static int maxNUmber(int []array ) {
        int largest=array[0];
        for (int i =0 ; i<array.length; i++){
            if (array[i]>largest){
                largest=array[i];
            }
        }
        return largest;
    }
    static int sum(int [] array){
        int sum=0;
        for (int i =0 ; i<array.length; i++){
            sum+=array[i];
        }
        int length=array.length;
        double avarage = sum/length;
        System.out.println(STR."avarage of  numbers in the array \{avarage}");
        return sum;
    }

    static int[] reversedArray(int[] array){
        int [] reverse = new int[7];
        int size = array.length-1;
        for (int i = 0; i < array.length; i++) {
            reverse[i]=array[size-i];
        }
        return reverse;
    }
    static int secondMac(int [] array){
        int first = array[0];
        int second = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i]>first){
                second=first;
                first=array[i];
            }
            else if (array[i]>second && array[i] != first){
                second=array[i];
            }
        }
        return second;
    }

    static void countEvenandOdd(int [] arr){
        int even= 0;
        int odd= 0;
        for (int i : arr){
            if (i%2==0){
                even++;
            }
            else {
                odd++;
            }
        }
        System.out.println("even count "+ even);
        System.out.println("odd count "+ odd);
    }
    static boolean isSorted(int[] arr){
// java
            if (arr == null || arr.length <= 1) return true;
            int prev = arr[0];
            for (int n : arr) {
                if (n < prev) return false;
                prev = n;
            }
            return true;
    }
    static int[] removeDEFAA(int[] arr) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j] && arr[i] != 0) {
                    arr[j] = 0;   // remove duplicate
                }
            }
        }

        return arr;
    }
    public static void frequencyCount(int[] args) {

        int[] arr = {2, 3, 2, 5, 3, 2};

        boolean[] visited = new boolean[arr.length];

        for (int i = 0; i < arr.length; i++) {

            // Skip if already counted
            if (visited[i]) {
                continue;
            }

            int count = 1;

            // Check for duplicates ahead
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;  // mark duplicate as counted
                }
            }

            System.out.println(arr[i] + " occurs " + count + " time(s)");
        }
    }


}
