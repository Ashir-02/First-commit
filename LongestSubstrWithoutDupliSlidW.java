import java.util.HashMap;

public class LongestSubstrWithoutDupliSlidW {
    public static void main(String[] args) {
        int arr[]={1,2,2,0,1,2,3};
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        int low=0;
        int maxlen=0;
        for(int high=0;high<n;high++){
            map.put(arr[high],map.getOrDefault(arr[high],0)+1);
            int k=high-low+1;
            while(map.size()<k){
                map.put(arr[low],map.get(arr[low])-1);
               if(map.get(arr[low])==0){
                map.remove(arr[low]);
               }
               low++;
               k=high-low+1;
        }
        int len=high-low+1;
        if(map.size()==k){
            maxlen=Math.max(maxlen,len);
        }
        }
    System.out.println("Longest Substring without Dupli: "+maxlen);
    
}
}
