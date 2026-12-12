class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        // for(int i=0; i<operations.length; i++){

        //     int isExist = operations[i][0];
        //     int change = operations[i][1];

        //     for(int j=0; j<nums.length; j++){
                
        //         if( nums[j] == isExist){
        //             nums[j] = change;
        //             break;
        //         }
        //     }
        // }

        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i],i);
        }

        for(int[] i : operations){

            int isExist = i[0];
            int change = i[1];

            int index = map.get(isExist);

            nums[index] = change;

            map.remove(isExist);

            map.put(change,index);

        }

        return nums;

    }   
}