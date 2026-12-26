import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;
public class twoSum{
    public static int[] findtwoSumIndices(int[] nums, int target) {
        //checking the complement of each element before storing the elements map.
        //if complement already exist of any element into the map, returning the current number index and its complement

        HashMap<Integer,Integer> map = new HashMap<>();
        int[] indexes = {-1,-1};
        for(int i = 0;i < nums.length;i++){
            int complement = (target - nums[i]);

            if(map.containsKey(complement)){
                int complementIndex = map.get(complement);
                indexes[0] = complementIndex;
                indexes[1] = i;
                break;
            }

            map.put(nums[i],i);
        }
        return indexes;
    }

    //main
    public static void main(String[] args){
        int[] nums = {2,7,11,15};
        int target = 9;

        int[] result = findtwoSumIndices(nums,target);
        System.out.println("Indexes of two element matching given target is:"+Arrays.toString(result));
    }
}