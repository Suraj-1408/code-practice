import java.util.List;
import java.util.ArrayList;
import java.lang.StringBuilder;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;

public class groupingAllAnagramsInList{
    public static List<List<String>> groupAnagrams(String[] strs) {
        
        List<List<String>> mainList = new ArrayList<>();
        // for(int i = 0;i < strs.length;i++){
        //     String currStr = strs[i];

        //     int flag = 0;
        //     for(int j = 0;j < mainList.size();j++){
        //         List<String> currSublist = mainList.get(j);
        //         String strSize = currSublist.get(0);

        //         if(strSize.length() == currStr.length()){
        //             currSublist.add(currStr);
        //             flag = 1;
        //             break;
        //         }
        //     }

        //     if(flag != 1){
        //         //creating new sublist and adding it into mainlist
        //         List<String> newSubList = new ArrayList<>();
        //         newSubList.add(currStr);
        //         mainList.add(newSubList);
        //     }
        // }



//LONG APPROACH BUT DIDN'T COMPLETED
    //     HashMap<List<String>,Integer> anagrams = new HashMap<>();
    //     for(int i = 0;i < strs.length;i++){
    //         String currstr = strs[i];

    //         if(!anagrams.containsValue(currstr.size())){
    //             List<String> sublist = new ArrayList<>();
    //             anagrams.put(sublist,currstr.size());
    //         }else{

    //             List<List<String>> allList = new ArrayList<>();

    //             for(Map.Entry<List<String>,Integer> entry : anagrams.entrySet()){
    //                 if(Objects.equals(entry.getValue(),currstr.size())){
    //                     List<String> currList = entry.getKey();
    //                     allList.add(currList);
    //                 }
    //             }
    //             List<String> newKey = checkAnagram(allList,currstr);
    //             for(Map.Entry<List<String>,Integer> entry : anagrams.entrySet()){
    //                 if(Objects.equals(entry.getValue(),newKey.size()-1)){
    //                     List<String> oldKey = entry.getKey();
    //                     anagrams.remove(oldKey);
    //                     anagrams.put(newKey,currstr.size());
    //                 }
    //             }
    //         }
    //     }
    // }

    //     //check the anagram and return the new key
    //     public List<String> checkAnagram(List<List<String>> strs, String newStr){
            
    //         if(strs.size() > 1){
    //             for(int i = 0;i < strs.size();i++){
    //                 List<String> currList = strs.get(i);
                    
    //                 String firstStr = currList.get(0);

    //             }
    //         }else{
    //             HashMap<Character,Integer> map1 = new HashMap<>();
    //             List<String> onelist = strs.get(0);
    
    //             StringBuilder s1 = new StringBuilder(onelist.get(0));
    //             int count = 1;
    //             for(int i = 0; i < s1.length();i++){
    //                 if(!map1.containsKey(s1.charAt(0))){
    //                     map1.put(s1.charAt(i),count);
    //                 }else{
    //                     int currCount = map1.get(s1.charAt(i));
    //                     map1.put(s1.charAt(i),currCount+1);
    //                 }
    //             }

    //             StringBuilder s2 = new StringBuilder(newStr);
    //             HashMap<Character,Integer> map2 = new HashMap<>();
    //             for(int i = 0;i < s2.length();i++){
    //                 if(!map2.containsKey(s2.charAt(i))){
    //                     map2.put(s2.charAt(i),count);
    //                 }else{
    //                     int currCount = map2.get(s2.charAt(i));
    //                     map2.put(s2.charAt(i),currCount+1);
    //                 }
    //             }


    //             if(map1.equals(map2)){
    //                 onelist.add(newStr);
    //                 return onelist;
    //             }else{
    //                 List<String> newmapList = new ArrayList<>();
    //                 newmapList.add(newStr);
    //                 return newmapList;
    //             }
    //         }


        //new and simplest approach - 
        //storing(KEY) - string as sorted characters
        //Value - list of all anagrams
        //for each string - sort it and check if its key exist in map.
        //if not exist - add the key and new list storing the original string word

            HashMap<String,List<String>> anagrams = new HashMap<>();

            for(int i = 0; i < strs.length;i++){
                //get the string and sort it 
                char[] charArr = strs[i].toCharArray();
                Arrays.sort(charArr);
                String str = new String(charArr);

                //check in map if key exist,
                if(!anagrams.containsKey(str)){
                    List<String> sublist = new ArrayList<>();
                    sublist.add(strs[i]);
                    anagrams.put(str,sublist);
                }else{
                    //fetch the existing list based on key.
                    List<String> currlist = anagrams.get(str);
                    currlist.add(strs[i]);
                }
            }


            //looping the map and collecting the values.
            List<List<String>> anagramsList = new ArrayList<>();
            for(Map.Entry<String,List<String>> entry : anagrams.entrySet()){
                anagramsList.add(entry.getValue());
            }

            return anagramsList;
        }


    //main
    public static void main(String[] args){
        String[] str = {"act","pots","tops","cat","stop","hat"};
        
        List<List<String>> mainList = groupAnagrams(str);
        System.out.println("Lists of String with same length:"+mainList);
    }
}