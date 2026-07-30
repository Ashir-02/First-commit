import java.util.*;

public class TripletSUMClosestTwoP {

    public static void main(String args[]) {

        int arr[] = {-1, 0, 1, 2, -1, -4};
        int n = arr.length;
        int target = 4;

        Arrays.sort(arr);

        int maxdiff = Integer.MAX_VALUE;
        int res = 0;

        for (int i = 0; i < n - 2; i++) {

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = arr[i] + arr[left] + arr[right];
                int diff = Math.abs(sum - target);

                if (diff < maxdiff) {
                    maxdiff = diff;
                    res = sum;
                }

                if (sum == target) {
                    System.out.println("Sum closest to target is : " + sum);
                    return;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        System.out.println("Sum closest to target is : " + res);
    }
}