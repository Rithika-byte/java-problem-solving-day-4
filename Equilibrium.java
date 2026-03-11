
import java.util.Scanner;


public class Equilibrium {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int  n=sc.nextInt();
        int arr[]=new int[n];
        int total=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            total+=arr[i];
        }
        int left=0; 
        for(int i=0;i<n;i++){
            int right=total-arr[i]-left;
            if(left==right){
                System.out.println(i);
                
            }
            left+=arr[i];    
        }
    }
}
