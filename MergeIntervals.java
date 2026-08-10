import java.util.*;
public class MergeIntervals {
    public static void main(String[] args) {
        int arr[][]={{1,3},{2,6},{8,10},{15,18}};
        List<List<Integer>> result=mergeIntervals(arr);
        System.out.println(result);
    }

    static List<List<Integer>> mergeIntervals(int [][] a){
       List<List<Integer>> res=new ArrayList<>();
       int n=a.length;

       Arrays.sort(a,(x,y)-> x[0]-y[0]);

       int start1=a[0][0];
       int end1=a[0][1];
       
       for(int i=1;i<n;i++){
          int start2=a[i][0];
          int end2=a[i][1];

          if(end1>=start2){
            start1=start1;
            end1=Math.max(end1,end2);
            continue;
          }
          res.add(Arrays.asList(start1,end1));
          start1=start2;
          end1=end2;
       }
       res.add(Arrays.asList(start1,end1));
       return res;
    }
}
