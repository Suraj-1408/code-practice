import java.util.Set;
import java.util.HashSet;

public class containsDuplicates{
    public static boolean containsDuplicateElement(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length;i++){
            if(set.contains(nums[i])){
                return true;
            }
            else{
                set.add(nums[i]);
            }
        }
        return false;
    }

    //main
    public static void main(String[] args){
        int[] nums = {1,2,3,1};
        boolean result = containsDuplicateElement(nums);
        System.out.println("Is Duplicate present:"+result);
    }
}