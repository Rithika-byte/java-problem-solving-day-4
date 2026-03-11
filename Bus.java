
import java.util.Scanner;
public class Bus {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int arr[]=new int[n];
        int sum=0;
        int count=1;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(sum+arr[i]<=m){
                sum+=arr[i];
            }
            else{
                count++;
                sum=arr[i];
            }
        }
        System.out.println(count);
    }
}





























