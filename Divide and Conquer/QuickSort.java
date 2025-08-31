class QuickSort{

    public static int partition(int arr[], int low, int high){
        int pivot = arr[high];
        int i = low - 1;
        for(int j=low; j<high; j++){
            if(arr[j]< pivot){
                i++;
                //swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        i++;
        int temp = arr[i];
        arr[i] = pivot;
        arr[high] = temp;
        return i;
    }

    public static void quickSort(int arr[], int low, int high){
        if(low < high){
            int pivot = partition(arr, low, high);

            quickSort(arr, low, pivot-1);
            quickSort(arr, pivot+1, high);

        }
    }

    public static void main(String[] args) {
        int arr[] = {4,3,2,5,6,1,9};
        int n = arr.length;
        quickSort(arr, 0, n-1);

        for (int idx = 0; idx < n; idx++) {
            System.out.print(arr[idx]+ " ");
            
        }
    }
}

// worst - O(n^2) --> when pivot is always the smallest or the largest element 
// that is array is sorted ascending or descending
// Avg case - O(nlogn)
