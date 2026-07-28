public class RemoveDuplicateTwoP {
    public static void main(String args[]){
        int arr[]={1,1,1,2,2,3,3,3,4,4};
        int i=0;
        int n=arr.length;
        for(int j=1;j<n;j++){
             if(arr[i]!=arr[j]){
               i++;
               arr[i]=arr[j];
            }
        }
        int uc=i+1;
        System.out.println("Number of unique elements "+ uc );

        for(int k=0;k<uc;k++)
        {
            System.out.print(arr[k] + " ");
        }
    }
}
