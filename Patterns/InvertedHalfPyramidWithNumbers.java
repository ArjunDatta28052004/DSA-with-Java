class InvertedHalfPyramidWithNumbers{
    public static void main(String args[]){

        for(int i=5; i>=1; i--){
            int a = 1;
            for(int j =1; j<=5; j++){
                
                if(j<=i){
                    System.out.print(a+" ");
                    a++;
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }





    }
}