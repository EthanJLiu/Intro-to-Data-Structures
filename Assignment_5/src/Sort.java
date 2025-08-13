import java.util.LinkedList;

public class Sort {

    private static void printArray(int[] arr) {
        for(int num : arr) 
            System.out.print(num + ", ");
    }

    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int toInsert = arr[i];
            int j;
            for(j = i; j>0 && toInsert > arr[j-1]; j--) {
                arr[j] = arr[j-1];
            }
            arr[j] = toInsert;
            printArray(arr);
            System.out.println();
        }
        System.out.println("final array: " );
        printArray(arr);
    }

    public static void mergeSort(int[] arr) {
        int[] temp = new int[arr.length];
        mergeSortHelper(arr, temp, 0, arr.length-1);
    }

    private static void mergeSortHelper(int[] arr, int[] temp, int start, int end) {
        if(start >= end)
            return;
        int middle = (start+end)/2;
        mergeSortHelper(arr, temp, start, middle);
        mergeSortHelper(arr, temp, middle + 1, end);
        merge(arr, temp, start, middle, middle + 1, end);
    }

    private static void merge(int[] arr, int[] temp, int leftStart, int leftEnd, int rightStart, int rightEnd) {
        int i = leftStart;
        int j = rightStart;
        int k = leftStart;
        
        while(i <= leftEnd && j <= rightEnd) {
            if (arr[i] < arr[j]) {
                temp[k] = arr[j];
                j++;
            } else {
                temp[k] = arr[i];
                i++;
            }
            k++;
        }

        while(i <= leftEnd){
            temp[k] = arr[i];
            i++;
            k++;
        }
        while(j <= rightEnd){
            temp[k] = arr[j];
            j++;
            k++;
        }

        for(int n = leftStart; n < rightEnd; n++) 
            arr[n] = temp[n];
        
        printArray(arr);
        System.out.println();
    }

    public static void quickSort(int[] arr) {
        quickSortHelper(arr, 0, arr.length-1);
    }

    private static void quickSortHelper(int arr[], int first, int last) {
        if(first >= last)
            return;
        int split = partition(arr, first, last);
        printArray(arr);
        System.out.println();
        quickSortHelper(arr, first, split);
        quickSortHelper(arr, split+1, last);
    }

    private static int partition(int[] arr, int first, int last) {
        int pivot = arr[(first + last)/2];
        int i = first -1;
        int j = last + 1;
        while(true) {
            do {
                i++;
            } while (arr[i] > pivot);
            do {
                j--;
            } while(arr[j] < pivot);
            
            if(i<j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }else
                return j;
        }
    }


    public static void bucketSort(int[] arr){
        int max = findMax(arr);
        LinkedList<Integer>[] buckets = new LinkedList[max + 1];
        for(int num : arr) {
            if(buckets[num] == null)
                buckets[num] = new LinkedList<Integer>();
            buckets[num].addFirst(num);
        }
        System.out.println("Buckets:");
        for (int i = 0; i < arr.length; i++) {
            for(int j = buckets.length-1; j > -1; j--) {
                if(buckets[j] != null) {
                    for (Integer num : buckets[j])
                        System.out.println(num);
                }
                while(buckets[j] != null && !buckets[j].isEmpty()) {
                    int toAdd = buckets[j].poll();
                    arr[i] = toAdd;
                    i++;
                }
            }
        }

        printArray(arr);

    }

    private static int findMax(int[] arr) {   
        int max = arr[0];
        for(int i = 1; i<arr.length; i++) {
            if (arr[i] > max)
                max = arr[i];
        }
        return max;
    }



}