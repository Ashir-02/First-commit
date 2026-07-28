public class selectionsort {
     static void selectionsort(int arr[]){
          int n=arr.length; 
        for(int i=0;i<n-1;i++){
            int minIndex=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[minIndex]){
                    minIndex=j;
                }
            }
          int temp=arr[i];
          arr[i]=arr[minIndex];
          arr[minIndex]=temp;      
              
         }
         
     }
    
     public static void main(String[] args) {
      
        int arr[]={6,5,1,3,9};
        selectionsort(arr);
        System.out.println("Printing the array");
        for(int value: arr){
            System.out.print(value + " "  );

        }

        }
}
