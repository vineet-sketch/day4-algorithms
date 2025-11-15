import java.util.Scanner;
import java.util.Arrays;

public class InsertionSort {
    public static int counter = 0;
    public static void insertionSort(int[] arr) {
        for(int i=1; i<arr.length; i++){
            int key = arr[i];
            int j = i-1;
            while(j>=0 && arr[j]>key) {
                arr[j+1] = arr[j];
                j--;
                counter++;
            }
            arr[j+1] = key;
            counter++;
        }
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
            insertionSort(numbers);
            System.out.println("The sorted array is:"+Arrays.toString(numbers));
            System.out.println("The number of comparisons done is:"+counter);
        } catch (NumberFormatException e) {
            System.out. println("An NumberFormatException occured: "+ e.getMessage());
        }
    }
}
