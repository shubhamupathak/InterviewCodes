package InterviewAsked;
import java.util.Arrays;
import java.util.HashSet;

public class SortAndRemoveDuplicates {

    public static int[] sortAndRemoveDuplicates(int[] arr) {
        // Convert the array to a HashSet to remove duplicates
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }

        // Convert the HashSet back to an array
        int[] uniqueArray = new int[set.size()];
        int index = 0;
        for (int num : set) {
            uniqueArray[index++] = num;
        }

        // Sort the array in ascending order
        Arrays.sort(uniqueArray);

        return uniqueArray;
    }

    public static void main(String[] args) {
        int[] inputArray = {24,15,1,-1,0,100};
        int[] resultArray = sortAndRemoveDuplicates(inputArray);

        System.out.println("Sorted array without duplicates:");
        System.out.println(Arrays.toString(resultArray));
    }
}
