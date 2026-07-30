import java.util.*;
public class SortedsqrTwoP{

    public static void main(String args[]){
        int arr[]={-4,-2,0,2,10};
        int n=arr.length;
        int res[]=new int[n];
       
        for(int i=0;i<n;i++)
        {
            arr[i]=arr[i]*arr[i];
        }
        int head=0;
        int tail=n-1;

        for(int pos=n-1;pos>=0;pos--){
            if(arr[head]>=arr[tail]){
                res[pos]=arr[head];
                head++;
            }
            else if(arr[head]<arr[tail]){
                res[pos]=arr[tail];
                tail--;
            }
        }
        System.out.println("Squared sorted array");
         for(int i=0;i<n;i++){
            System.out.print(res[i]+ ",");
         }
        }
      
    }
