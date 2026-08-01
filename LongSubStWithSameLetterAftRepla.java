public class LongSubStWithSameLetterAftRepla {
    public static int CharacterReplacement(String s,int k){
        int count[]=new int[26];
        int low=0;
        int maxfreq=0;
        int result=0;
        for(int high=0;high<s.length();high++){
            char c=s.charAt(high);
            count[c-'A']++;
            maxfreq=Math.max(maxfreq, count[c-'A']);

            if((high-low+1)-maxfreq >k){
                count[s.charAt(low)-'A']--;
                low++;
            }
            result = Math.max(result,high-low+1);
        }
        return result;
    }
    public static void main(String[] args) {
        LongSubStWithSameLetterAftRepla sol=new LongSubStWithSameLetterAftRepla();
        System.out.println(sol.CharacterReplacement("ABAB",2));
        System.out.println(sol.CharacterReplacement("AABABBAA",1));

    }
}
