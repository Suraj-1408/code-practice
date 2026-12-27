import java.util.Arrays;
public class computeProductExceptSelf{
    public static int[] productExceptSelf(int[] nums) {
        // int[] result = new int[nums.length];

        // for(int i = 0; i < nums.length;i++){
        //     int product = 1;
        //     for(int j = 0; j < nums.length;j++){
        //         if(i != j){
        //             product = product * nums[j];
        //         }
        //     }
        //     result[i] = product;
        // }
        // return result;  


        //pass1 - compute the product from left to right;
        int[] left = new int[nums.length];
        left[0] = 1;

        for(int i = 1;i < nums.length;i++){
            left[i] = left[i-1] * nums[i-1];
        } 

        //pass2 - using the left array and computing the product from right to left;
        int right = 1;
        for(int j = nums.length-1;j >= 0;j--){
            left[j] = left[j] * right;
            right = right * nums[j];
        }
        return left;
    }

    //main 
    public static void main(String[] args){
        int[] nums = {1,2,3,4};
        int[] result = productExceptSelf(nums);

        System.out.println("Product Array except self:"+Arrays.toString(result)); 
    }
}