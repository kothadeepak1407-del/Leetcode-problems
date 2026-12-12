class Solution {
        public long maxProduct(int[] nums) {
                int max1 = 0;
                        int max2 = 0;

                                for (int num : nums) {
                                            int absVal = Math.abs(num);
                                                        if (absVal > max1) {
                                                                        max2 = max1;
                                                                                        max1 = absVal;
                                                                                                    } else if (absVal > max2) {
                                                                                                                    max2 = absVal;
                                                                                                                                }
                                                                                                                                        }

                                                                                                                                                return (long) max1 * max2 * 100_000L;
                                                                                                                                                    }
                                                                                                                                                    }
