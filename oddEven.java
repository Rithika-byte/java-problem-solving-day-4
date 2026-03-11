
import java.util.Scanner;


public class oddEven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int t2[]=new int[n];
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                System.out.print(arr[i]+" ");
            }
            else{
                t2[i]=arr[i];
            }
        }
        for(int i=0;i<n;i++){
            if(t2[i]>0){
                System.out.print(t2[i]+" ");
            }
        }
    }
}
