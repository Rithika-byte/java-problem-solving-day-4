
import java.util.Scanner;


public class Largest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        largest(arr);
    }

    public static void largest(int[] arr){
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        
        int max2=0;
        for(int i=0;i<n;i++){
            if(arr[i]>max2 && arr[i]<max){
                max2=arr[i];
            }
        }
        System.out.println(max2);
    }
}
