import java.util.*;
public class SubarrayMaxSumSlidWin {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int arr[]={2,1,5,1,3,2};
        int n =arr.length;
        int k;
        int sum=0;
        System.out.println("enter k");
        k=in.nextInt();
        int low=0;
        int high=k-1;
        for(int i=0;i<k;i++){
            sum=sum+arr[i];
        }
        int res=0;
        while(high<=n){
            res=Math.max(res,sum);
            low++;
            high++;
             if(high==n){
                break;
             }
             sum=sum-arr[low-1]+arr[high];

        }
        System.out.println("maximum sum of subarray "+k+" is: "+res);
    }
}
