public class MaxSubArrWithOneDelKAdALGO {
    public static void main(String[] args) {
        int arr[]={1,-2,0,3};
        int n=arr.length;
        int nodelete=arr[0];
        int onedelete=Integer.MIN_VALUE;
        int ans=arr[0];
        for(int i=1;i<n;i++){
            int prevnodel=nodelete;
            int v1=nodelete+arr[i];
            int v2=arr[i];
            nodelete=Math.max(v1, v2);
            if(onedelete==Integer.MIN_VALUE){
                onedelete=prevnodel;
            }
            else{
              onedelete=Math.max(onedelete+arr[i],nodelete);
            }
            ans=Math.max(ans,Math.max(nodelete,onedelete));
        }
        System.out.println(ans);
    }
}
