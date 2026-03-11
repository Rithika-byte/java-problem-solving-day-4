
import java.util.Scanner;

public class MatrixDiagonalSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        diagonal(arr);
    }
    public static void diagonal(int[][] arr){
        int sum=0;
        int n=arr.length;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i][i];
            sum+=arr[i][n-1-i];
        }
        if(n%2==1){
            sum=sum-arr[n/2][n/2];
        }
        System.out.println(sum);
    }
}
