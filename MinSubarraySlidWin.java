
public class MinSubarraySlidWin {
    public static void main(String[] args) {
        int arr[]={2,1,5,1,3,2};
        int n=arr.length;
        int sum=0;
        int low=0;
        int high=0;
        int target=4;
        int res=Integer.MAX_VALUE;
        while(high<n){
            sum=sum+arr[high];
            while(sum>=target){
                int len=high-low+1;
                res=Math.min(res, len);
                sum=sum-arr[low];
                low++;
            }
            high++;
        }
        System.out.println("Min SubArray: "+res);
    }
}
