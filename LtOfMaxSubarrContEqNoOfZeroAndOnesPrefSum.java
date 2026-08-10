import java.util.HashMap;

public class LtOfMaxSubarrContEqNoOfZeroAndOnesPrefSum {
    public static void main(String[] args) {
        int arr[]={0,1,1,1,1,1,0,0,0};
        int n=arr.length;
        int zero=0;
        int one=0;
        int res=0;
        HashMap<Integer,Integer> length = new HashMap<>();
        length.put(0,-1);

        for(int i=0;i<n;i++){
            if(arr[i]==0){
                zero++;
            }
            else if(arr[i]==1){
                one++;
            }
            int diff=zero-one;
            if(diff==0){
                res=Math.max(res,i+1);
            }
            else if(length.containsKey(diff)){
                int len=i-length.get(diff);
                res=Math.max(res,len);
            }
            else{
                length.put(diff,i);
            }

        }
        System.out.println(res);
    }
}
