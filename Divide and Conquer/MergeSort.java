class MergeSort{
    public static void conquer(int arr[], int start, int mid ,int end) {
        // creating an array
        int merged[] = new int[end-start+1];
        int idx1 = start;
        int idx2 = mid+1;
        int x = 0;
        while(idx1 <= mid && idx2 <= end){
            if(arr[idx1] <= arr[idx2]){
                merged[x++] = arr[idx1++];
            }else{
                merged[x++] = arr[idx2++];
            }
        }
        while(idx1<=mid){
            merged[x++] = arr[idx1++];
        }

        while(idx2 <= end){
            merged[x++] = arr[idx2++];
        }

        for (int idx = 0, j = start; idx < merged.length; idx++) {
            arr[j++] = merged[idx];
            
        }
    }
    
    public static void divide(int arr[], int start, int end){
        if(start >= end){
            return;
        }
        
        int mid = start + (end-start)/2;

        divide(arr, start, mid);
        divide(arr, mid+1, end);
        conquer(arr, start, mid, end);

    }
    public static void main(String[] args) {
        int arr[] = {4,3,2,5,6,1,9};
        int n = arr.length;
        divide(arr, 0, n-1);
        for (int idx = 0; idx < n; idx++) {
            System.out.print(arr[idx]+" ");
            
        }
    }
}