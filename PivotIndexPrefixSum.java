public class PivotIndexPrefixSum {
    public static void main(String[] args) {
        int arr[]={1,7,3,6,5,6};
        int n=arr.length;
        int left=0;
        int right;
        int sum=0;
        for(int i=0;i<n;i++){
           sum=sum+arr[i];
         }
        for(int i=1;i<n;i++){
            left+=arr[i-1];
            right=sum-left-arr[i];
            if(left==right){
                System.out.println("pivot index: "+i);
            }
        }
    }
    
}
