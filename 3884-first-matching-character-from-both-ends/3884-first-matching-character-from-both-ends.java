public class Main {
        public static void main(String[] args) {
                Solution sol = new Solution();
                        
                                System.out.println(sol.firstMatchingIndex("abcacbd")); // Output: 1
                                        System.out.println(sol.firstMatchingIndex("abc"));     // Output: 1
                                                System.out.println(sol.firstMatchingIndex("abcdab"));  // Output: -1
                                                    }
                                                    }

                                                    class Solution {
                                                        public int firstMatchingIndex(String s) {
                                                                int left = 0;
                                                                        int right = s.length() - 1;

                                                                                while (left <= right) {
                                                                                            if (s.charAt(left) == s.charAt(right)) {
                                                                                                            return left;
                                                                                                                        }
                                                                                                                                    left++;
                                                                                                                                                right--;
                                                                                                                                                        }

                                                                                                                                                                return -1;
                                                                                                                                                                    }
                                                                                                                                                                    }
