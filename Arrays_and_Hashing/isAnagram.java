import java.util.Map;
import java.util.HashMap;
import java.lang.StringBuilder;

public class isAnagram{
    public static boolean findifgivenStringisAnagram(String s, String t) {
        
        if(s.length() == t.length()){

            HashMap<Character,Integer> map1 = new HashMap<>();
            HashMap<Character,Integer> map2 = new HashMap<>();

            StringBuilder s1 = new StringBuilder(s);
            StringBuilder t1 = new StringBuilder(t);
            
            int count = 1;
            for(int i = 0; i < s1.length();i++){
                if(!map1.containsKey(s1.charAt(i))){
                    map1.put(s1.charAt(i),count);
                }
                else{
                    int currCount = map1.get(s1.charAt(i));
                    map1.put(s1.charAt(i),currCount+1);
                }
            }


            int count1 = 1;
            for(int i = 0; i < t1.length();i++){
                if(!map2.containsKey(t1.charAt(i))){
                    map2.put(t1.charAt(i),count1);
                }
                else{
                    int currCount = map2.get(t1.charAt(i));
                    map2.put(t1.charAt(i),currCount+1);
                }
            }

            if(map1.equals(map2)){
                return true;
            }
        }

        return false;
    }

    //main
    public static void main(String[] args){
        String s = "rat";
        String t = "car";

        boolean result = findifgivenStringisAnagram(s,t);
        System.out.println("Is given two string anagram:"+result);
    }
}