class Solution {
        public int minimumBuckets(String hamsters) {
                int n = hamsters.length();
                        int buckets = 0;

                                for (int i = 0; i < n; i++) {
                                            if (hamsters.charAt(i) == 'H') {
                                                            // Prioritize placing a bucket to the right (i + 1)
                                                                            // so it can also feed a potential hamster at i + 2
                                                                                            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                                                                                                                buckets++;
                                                                                                                                    i += 2; // Skip i + 1 (bucket) and i + 2 (already fed)
                                                                                                                                                    } 
                                                                                                                                                                    // Otherwise, we must place a bucket to the left (i - 1)
                                                                                                                                                                                    else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                                                                                                                                                                                                        buckets++;
                                                                                                                                                                                                                        } 
                                                                                                                                                                                                                                        // No empty space on either side
                                                                                                                                                                                                                                                        else {
                                                                                                                                                                                                                                                                            return -1;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                        return buckets;
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                            }
