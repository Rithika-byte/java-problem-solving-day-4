
import java.util.Scanner;

public class Convert1D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int arr[]=new int[n1];
        for(int i=0;i<n1;i++){
            arr[i]=sc.nextInt();
        }
        int m=sc.nextInt();
        int n=sc.nextInt();
        int arr2[][]=construct2D(arr,m,n);
        if(arr2.length==0){
            System.out.println("Not possible to build");
        }
        else{
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    System.out.print(arr2[i][j]+" ");
                }
                System.out.println();
            }
        }
    }
    public static int[][] construct2D(int[]arr,int m,int n){
        if(arr.length!=m*n){
            return new int[0][0];
        }
        int result[][]=new int[m][n];
        for(int i=0;i<arr.length;i++){
            int row=i/n;
            int col=i%n;
            result[row][col]=arr[i];
        }
        return result;
    }
}
