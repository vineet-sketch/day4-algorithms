import java.util.Scanner;
import java.util.Arrays;

public class MergeSort {
    
    static int[] merge(int[] left, int[] right) {
        int leftPointer = 0, rightPointer = 0, mergedArrayPointer = 0;
        int[] mergedArray = new int[left.length + right.length];
        while(leftPointer<left.length && rightPointer<right.length) {
            if(left[leftPointer] < right[rightPointer]) {
                mergedArray[mergedArrayPointer] = left[leftPointer];
                mergedArrayPointer++;
                leftPointer++;
            }
            else if(left[leftPointer] > right[rightPointer]) {
                mergedArray[mergedArrayPointer] = right[rightPointer];
                mergedArrayPointer++;
                rightPointer++;
            }
            else {
                mergedArray[mergedArrayPointer] = left[leftPointer];
                mergedArrayPointer++;
                leftPointer++;
                mergedArray[mergedArrayPointer] = right[rightPointer];
                mergedArrayPointer++;
                rightPointer++;
            }
        }
        while (rightPointer<right.length) {
            mergedArray[mergedArrayPointer] = right[rightPointer];
                mergedArrayPointer++;
                rightPointer++;
        }
        while (leftPointer<left.length) {
            mergedArray[mergedArrayPointer] = left[leftPointer];
                mergedArrayPointer++;
                leftPointer++;
        }
        return mergedArray;
    }

    public static int[] mergeSort(int[] arr) {
        if(arr.length<=1)
            return arr;
        int mid = arr.length/2;
        int[] leftUnsorted = new int[mid];
        int[] rightUnsorted = new int[arr.length-mid];
        for(int i=0; i<mid; i++)
            leftUnsorted[i] = arr[i];
        for(int j=0; j<arr.length-mid; j++)
            rightUnsorted[j] = arr[j+mid];
        return merge(mergeSort(leftUnsorted), mergeSort(rightUnsorted));
    }

    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter input array of numbers separted by single space:");
            String line = sc.nextLine();
            String[] numberStrings = line.split(" ");
            int[] numbers = new int[numberStrings.length];
            for(int i=0; i<numberStrings.length; i++)
                    numbers[i] = Integer.parseInt(numberStrings[i]);
            System.out.println("Input array is as follows:");
            for(int i=0; i<numbers.length; i++)
                System.out.print(numbers[i]+" ");
            System.out.println();
            System.out.println("The sorted array is:"+Arrays.toString(mergeSort(numbers)));
        } catch (NumberFormatException e) {
            System.out. println("An NumberFormatException occured: "+ e.getMessage());
        }
    }
}
