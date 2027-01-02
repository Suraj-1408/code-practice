import java.util.Set;
import java.util.HashSet;

public class longestConsecutiveSequence{
    public static int longestConsecutive(int[] nums) {

        
        HashSet<Integer> arrelement = new HashSet<>();
        //first adding all the numbers into the set
        for(int i = 0;i < nums.length;i++){
            if(!arrelement.contains(nums[i])){
                arrelement.add(nums[i]);
            }
        }


        //now looping that set, And for each element checking the longest consecutive sequence and updating
        //maxlen accordingly
        int maxLen = 0;
        for(int num : arrelement){
           
            if(!arrelement.contains(num-1)){
                int currNum = num;
                int currLen = 1;


                while(arrelement.contains(currNum+1)){
                    currNum++;
                    currLen++;
                }

                maxLen = currLen > maxLen ? currLen : maxLen;
            }
        }
        return maxLen;
    }

    //main
    public static void main(String[] args){
        int[] nums = {2,20,4,10,3,4,5};
        int longestConsecutiveSeq = longestConsecutive(nums);
        System.out.println("Longest consecutive sequence where each number in the sequence is exactly greater then one:"+longestConsecutiveSeq);
    }
}