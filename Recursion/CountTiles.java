public class CountTiles{
    // tiles are of size 1xm

    public static int countTiles(int n, int m){
        // base case
        if(n==m){
            return 2;
        }
        if(n<m){
            return 1;
        }


        // vertically placed
        int vertically = countTiles(n-m, m);

        // horizontally placed
        int horizontally = countTiles(n-1, m);

        return vertically + horizontally;
    }


    public static void main(String[] args) {
        int n =4, m =2;
        System.out.println(countTiles(n, m));
        
    }
}