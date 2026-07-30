import java.util.*;
public class TripSumSmallerTwop {
    public static void main(String[] args) {
        int arr[]={-1,0,2,3};
        int n= arr.length;
        Arrays.sort(arr);
        int c=0;
        int target=3;
        for(int i=0;i<n-2;i++){
            int left=i+1;
            int right=n-1;
            while(left<right){
                int sum=arr[i]+arr[left]+arr[right];
                if(sum>=target){
                    right--;
                }
                else if(sum<target){
                  c+=(right-left);
                  left++;
                }
                
            }
        }
        System.out.println("Number of sum closest: "+c);
    }
}
