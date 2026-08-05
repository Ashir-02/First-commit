public class MaxSubarraySumKADANESALGO {
   
    public static void main(String[] args) {
        int arr[]={-2,1,3,-1,4};
        int bestending=arr[0];
        int ans=arr[0];
        int n=arr.length;
        for(int i=1;i<n;i++){
            int v1=bestending+arr[i];
            int v2=arr[i];
            bestending=Math.max(v1,v2);
            ans=Math.max(ans,bestending);
        }
        System.out.println(ans);

    }
}

