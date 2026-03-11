
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int temp[]=new int[n];
        for(int i=0;i<n;i++){
            int idx=i;
            int prod=1;
            for(int j=0;j<n;j++){    
                if(idx!=j){
                    prod*=arr[j];
                }
            temp[i]=prod;
        }
           
    }
     for(int k=0;k<n;k++){
            System.out.print(temp[k]+" ");
        }
}

}
