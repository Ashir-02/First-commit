public class MaxAbsoluteSumKadAlgo {
   public static void main(String[] args) {
        int arr[]={-2,1,3,-1,4};
       
        int ans=arr[0];
        int n=arr.length;
        int maxending=arr[0];
        int minending=arr[0];
        for(int i=1;i<n;i++){
           
            maxending=Math.max(maxending+arr[i],arr[i]);
            minending=Math.min(minending+arr[i],arr[i]);
            minending=Math.abs(minending);
            ans=Math.max(ans,Math.max(maxending,minending));
        }
        System.out.println(ans);
}
}
