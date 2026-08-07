import java.util.HashMap;
public class SubArrSumEqualsToKPrefSum {
    

    public static void main(String[] args) {
        int arr1[] = {1, 1, 1};
        System.out.println(subarraySum(arr1, 2)); 

        int arr2[] = {1, 2, 3};
        System.out.println(subarraySum(arr2, 3)); 
        int arr3[] = {1, -1, 0};
        System.out.println(subarraySum(arr3, 0));
    }

    static int subarraySum(int arr[], int k) {
        HashMap<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

      
            int needed = prefixSum - k;
            if (prefixCount.containsKey(needed)) {
                count += prefixCount.get(needed);
            }

       
            prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }
}