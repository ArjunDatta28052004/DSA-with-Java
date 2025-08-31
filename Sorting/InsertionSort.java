class InsertionSort{
    public static void main(String[] args) {
        int arr[] = {4,2,5,1,8,9,35};
        for (int idx = 1; idx < arr.length; idx++) {
            int current = arr[idx];
            int j = idx-1;
            while(j>=0 && current<arr[j]){
                arr[j+1] = arr[j];
                j--;
            }

            //placement
            arr[j+1] = current;
        }
        for (int idx = 0; idx < arr.length; idx++) {
            System.out.print(arr[idx]+ " ");
        }
    }
}