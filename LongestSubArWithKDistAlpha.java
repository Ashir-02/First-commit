import java.util.HashMap;

public class LongestSubArWithKDistAlpha {
    public static void main(String args[]){
        char arr[]={'a','a','b','a','c','b'};
        int n=arr.length;
        int k=2;
        HashMap<Character,Integer>map=new HashMap<>();
        int low=0;
        int maxlen=0;
        for(int high=0;high<n;high++){
            map.put(arr[high],map.getOrDefault(arr[high],0)+1);
            while(map.size()>k){
                map.put(arr[low],map.get(arr[low])-1);
                if(map.get(arr[low])==0){
                    map.remove(arr[low]);
                }
                low++;
            }
           if(map.size()==k){
                        maxlen=Math.max(maxlen, high-low+1);
           }
            
        }
        System.out.println("Longest len Subarray with Distinct Alphabet: "+maxlen);
    }
}
