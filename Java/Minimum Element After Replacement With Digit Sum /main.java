public class main{
    public int minElement(int[] nums){
        int ext = Integer.MAX_VALUE;
        int ans = 0;
        for(int i = 0; i < nums.length; i++){
            int min = nums[i];
            int hold = 0;
              while (min>0){
                hold+=min%10;
                min=min/10;}    
            if(ext > hold){
                ext = hold;
            }
        }
        return ext;
    }
}