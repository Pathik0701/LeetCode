package ArraysAndHashing;

import java.util.HashMap;
import java.util.Map;

class SingleNumber_136 {
    public int singleNumber(int[] nums) {
        Map<Integer, Integer> times = new HashMap<>();
        for(int num : nums){
            times.put(num, times.getOrDefault(num,0)+1);
        }
        int var = 0;
        for(int n: nums){
            if(times.get(n) == 1){
                var = n;
            }
        }
        return var;
    }
}