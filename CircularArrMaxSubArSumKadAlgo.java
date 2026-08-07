public class CircularArrMaxSubArSumKadAlgo {
 public static void main(String[] args) {
        int arr[]={5,-3,3,-6,3};
        int maxending=arr[0];
        int minending=arr[0];
       int maxans=arr[0];
       int minans=arr[0];

        int n=arr.length;
        int sum=arr[0];
        for(int i=1;i<n;i++){
            sum=sum+arr[i];
            maxending=Math.max(maxending+arr[i],arr[i]);
            maxans=Math.max(maxans,maxending);
            minending=Math.min(minending+arr[i],arr[i]);
            minans=Math.min(minans,minending);
           
        }
        int finans;
        if(maxans<0){
            finans=maxans;
        }
        else{
         finans=Math.max(maxans,sum-minans);
        }
        System.out.println(finans);

    }
}


