public class insertionsort {
    static void Insertionsort(int arr[]){
       int n=arr.length; 
        for(int i=1;i<n;i++){
            int curr = i;
            int prev =i-1;
            int currValue = arr[i];
            while(prev>=0 && currValue<arr[prev]){
                arr[prev+1] = arr[prev];
                prev--;
            }
        arr[prev+1]=currValue;
      }
    } 
    
  public static void main(String[] args) {
      
        int arr[]={8,7,2,4,9};
        Insertionsort(arr);
        System.out.println("Printing the array");
        for(int value: arr){
            System.out.print(value + " "  );

        }

        }
    }
