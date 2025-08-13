import java.util.LinkedList;

public class Test {
    public static void main(String[] args) {
        int[] arr = {26, 13, 72, 3, 17, 37, 0, 17, 73, 45};
        Sort.insertionSort(arr); 
        Sort.mergeSort(arr); 
        Sort.quickSort(arr); 
        Sort.bucketSort(arr); 
    }

    /*given the relatively small array size, insertion sort seems the most efficient. Merge sort takes extra steps to copy the 
    data to and from the temporary array. Quick sort will make extra comparisons than needed for this specific array of this 
    size during the recursive merge calls. For bucket sort, the range of values was from [0, 73] while the array size was only 10,
    so there was a lot of extraneous comparisons done to check if buckets were empty. 
    */
}
