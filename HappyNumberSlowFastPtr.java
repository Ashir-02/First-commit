public class HappyNumberSlowFastPtr {
    public static void main(String args[]){
        
        System.out.println(IsHappy(58));
        System.out.println(IsHappy(19));
    }
    static int sqr(int n)
    {
        int sum=0;
        while(n>0){
            int d=n%10;
            sum=sum+(d*d);
            n=n/10;
        }
        return sum; 
    }
    static boolean IsHappy(int n){
        int slow=n;
        int fast=n;
         while (fast != 1) {
            slow = sqr(slow);       
            fast = sqr(sqr(fast));   

            if (slow == fast && slow != 1) {
                return false; 
            }
        }

        return true; 
    }
}