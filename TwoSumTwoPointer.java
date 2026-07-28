import java.util.*;
public class TwoSumTwoPointer {
    public static void main(String args[]){
        int arr[]={11,2,7,15,4};
        int target=9;
        int n=arr.length;
        Arrays.sort(arr);
        int left =0;
        int right=n-1;

        while(left<right)
        {
            int sum =arr[left]+arr[right];
            if(sum==target){
                System.out.println("Numbers are "+arr[left]+ " and "+arr[right]);
                return;
            }
            else if(sum<target){
                left++;
            }
            else if(sum>target){
                right--;
            }

        }
        System.out.println("No pair found");
    }
}
