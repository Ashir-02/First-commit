//Maximum number of fruits in basket which is k distinct

import java.util.HashMap;

public class FruitsInBasket {
    public static void main(String[] args) {
        int arr[]={0,1,2,2};
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        int k=2;
        int low=0;
        int maxfruits=0;
        for(int high=0;high<n;high++){
             map.put(arr[high],map.getOrDefault(arr[high],0)+1);
             while(map.size()>k){
                map.put(arr[low],map.get(arr[low])-1);
                if(map.get(arr[low])==0){
                    map.remove(arr[low]);
                }  
             low++;
            }
            if(map.size()==k || map.size()<k){
                maxfruits=Math.max(maxfruits,high-low+1);
            }
        }
        System.out.println("Maximum "+k+" types of fruits in basket: "+maxfruits);
    }
}
