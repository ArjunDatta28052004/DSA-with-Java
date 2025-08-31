class SelectionSort{
    public static void main(String[] args) {
        int arr[] = {9,23,2,1,5,10,22};
        for (int idx = 0; idx < arr.length-1; idx++) {
            int min = idx;
            for (int j = idx+1; j < arr.length; j++) {
                if(arr[j]<arr[min]){
                    min = j;
                }
                
            }
            int temp = arr[min];
            arr[min] = arr[idx];
            arr[idx] = temp;
            
            
        }
        for (int idx = 0; idx < arr.length; idx++) {
            System.out.print(arr[idx]+ " ");
        }
    }
}