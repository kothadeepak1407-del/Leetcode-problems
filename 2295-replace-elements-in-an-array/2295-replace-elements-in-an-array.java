import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
            Map<Integer, Integer> pos = new HashMap<>();
                    
                            // Store each number's current index
                                    for (int i = 0; i < nums.length; i++) {
                                                pos.put(nums[i], i);
                                                        }
                                                                
                                                                        // Apply each replacement in O(1) time
                                                                                for (int[] op : operations) {
                                                                                            int oldVal = op[0];
                                                                                                        int newVal = op[1];
                                                                                                                    
                                                                                                                                int index = pos.remove(oldVal);
                                                                                                                                            nums[index] = newVal;
                                                                                                                                                        pos.put(newVal, index);
                                                                                                                                                                }
                                                                                                                                                                        
                                                                                                                                                                                return nums;
                                                                                                                                                                                    }
                                                                                                                                                                                    }