import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
            Map<Integer, Deque<Integer>> routes = new HashMap<>();
                    Map<Integer, Integer> netFlow = new HashMap<>();

                            for (int[] segment : pairs) {
                                        int departure = segment[0];
                                                    int arrival = segment[1];
                                                                routes.computeIfAbsent(departure, k -> new ArrayDeque<>()).push(arrival);
                                                                            netFlow.put(departure, netFlow.getOrDefault(departure, 0) + 1);
                                                                                        netFlow.put(arrival, netFlow.getOrDefault(arrival, 0) - 1);
                                                                                                }

                                                                                                        int anchor = pairs[0][0];
                                                                                                                for (Map.Entry<Integer, Integer> entry : netFlow.entrySet()) {
                                                                                                                            if (entry.getValue() == 1) {
                                                                                                                                            anchor = entry.getKey();
                                                                                                                                                            break;
                                                                                                                                                                        }
                                                                                                                                                                                }

                                                                                                                                                                                        Deque<Integer> frontier = new ArrayDeque<>();
                                                                                                                                                                                                frontier.push(anchor);
                                                                                                                                                                                                        List<Integer> reversedStops = new ArrayList<>();

                                                                                                                                                                                                                while (!frontier.isEmpty()) {
                                                                                                                                                                                                                            int currentHub = frontier.peek();
                                                                                                                                                                                                                                        Deque<Integer> outgoing = routes.get(currentHub);
                                                                                                                                                                                                                                                    if (outgoing != null && !outgoing.isEmpty()) {
                                                                                                                                                                                                                                                                    frontier.push(outgoing.pop());
                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                reversedStops.add(frontier.pop());
                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                                                                                                            Collections.reverse(reversedStops);

                                                                                                                                                                                                                                                                                                                                    int[][] orderedSegments = new int[pairs.length][2];
                                                                                                                                                                                                                                                                                                                                            for (int step = 0; step < reversedStops.size() - 1; step++) {
                                                                                                                                                                                                                                                                                                                                                        orderedSegments[step][0] = reversedStops.get(step);
                                                                                                                                                                                                                                                                                                                                                                    orderedSegments[step][1] = reversedStops.get(step + 1);
                                                                                                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                                                                                                    return orderedSegments;
                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                        }