import java.util.Map;
import  java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class topKFrequentElement{
    public static int[] topKFrequent(int[] nums, int k) {
     HashMap<Integer,Integer> frequency = new HashMap<>();

        int count = 1;
        for(int i = 0; i < nums.length;i++){
            if(!frequency.containsKey(nums[i])){
                frequency.put(nums[i],count);
            }else{
                int currCount = frequency.get(nums[i]);
                frequency.put(nums[i],currCount+1);
            }
        }

        
        //copying the keyset to list.
        List<Integer> keys = new ArrayList<>(frequency.keySet());

        //now sorting the list(keys) based on maximum frequency count
        keys.sort((k1,k2) -> frequency.get(k2).compareTo(frequency.get(k1)));

        int[] result = new int[k];
        for(int i = 0;i < k;i++){
            result[i] = keys.get(i);
        }
        return result;
    }


    //main
    public static void main(String[] args){
        int[] nums = {7,7};
        int k = 1;

        int[] result = topKFrequent(nums,k);
        System.out.println("Top K frequent elements:"+Arrays.toString(result));
    }
}