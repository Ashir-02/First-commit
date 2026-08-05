public class MaxSubArrProdKADaLGO {
    public static void main(String[] args) {
        int arr[]={-2,1,3,-1,4};
        int minending=arr[0];
        int maxending=arr[0];
        int ans=arr[0];
        int n=arr.length;
        for(int i=1;i<n;i++){
            int v1=minending*arr[i];
            int v2=maxending*arr[i];
            int v3=arr[i];
            maxending=Math.max(v3,Math.max(v2,v1));
            minending=Math.min(v3,Math.min(v2,v1));
            ans=Math.max(ans,Math.max(maxending,minending));
        }
        System.out.println(ans);

    }
}

    
