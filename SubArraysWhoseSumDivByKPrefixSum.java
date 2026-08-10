import java.util.HashMap;

public class SubArraysWhoseSumDivByKPrefixSum {
    public static void main(String[] args) {
        int arr[]={1,2,-5,4,6};
        int sum=21;
        System.out.println(SubArraySumDivByK(arr,2));
      
    }
    static int SubArraySumDivByK(int arr[],int k){
        HashMap<Integer,Integer> prefixCount = new HashMap<>();
        prefixCount.put(0,1);

        int prefixsum=0;
        int count=0;

        for(int i=0;i<arr.length;i++){
            prefixsum+=arr[i];
            int rem=prefixsum%k;
            if(rem<0){
                rem=rem+k;
            }
            if(prefixCount.containsKey(rem)){
               count+=prefixCount.get(rem);
            }
           prefixCount.put(rem,prefixCount.getOrDefault(rem,0)+1);
        }
        return count;
    }
}
