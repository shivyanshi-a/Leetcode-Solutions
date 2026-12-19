
import java.util.*;

class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> events = new ArrayList<>();

        for (int[] b : buildings) {
            events.add(new int[]{b[0], -b[2]});
            events.add(new int[]{b[1], b[2]});
        }

        events.sort((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        pq.offer(0);

        List<List<Integer>> result = new ArrayList<>();
        Map<Integer, Integer> heightCount = new HashMap<>();
        heightCount.put(0, 1);

        int prevMax = 0;

        for (int[] event : events) {
            int x = event[0];
            int h = event[1];

            if (h < 0) {
                int height = -h;
                pq.offer(height);
                heightCount.put(height,
                    heightCount.getOrDefault(height, 0) + 1);
            } else {
                heightCount.put(h, heightCount.get(h) - 1);
            }

            while (!pq.isEmpty() &&
                   heightCount.getOrDefault(pq.peek(), 0) == 0) {
                pq.poll();
            }

            int currentMax = pq.peek();

            if (currentMax != prevMax) {
                result.add(Arrays.asList(x, currentMax));
                prevMax = currentMax;
            }
        }

        return result;
    }
}
