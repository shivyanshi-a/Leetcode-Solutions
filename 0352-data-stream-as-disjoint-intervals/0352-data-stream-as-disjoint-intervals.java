class SummaryRanges {

    TreeMap<Integer, Integer> map;

    public SummaryRanges() {
        map = new TreeMap<>();
    }

    public void addNum(int value) {
        if (map.containsKey(value)) return;

        Integer lower = map.floorKey(value);
        Integer higher = map.ceilingKey(value);

        if (lower != null && higher != null &&
            map.get(lower) + 1 == value && higher - 1 == value) {

            map.put(lower, map.get(higher));
            map.remove(higher);

        } else if (lower != null && map.get(lower) + 1 >= value) {

            map.put(lower, Math.max(map.get(lower), value));

        } else if (higher != null && higher - 1 == value) {

            map.put(value, map.get(higher));
            map.remove(higher);

        } else {
            map.put(value, value);
        }
    }

    public int[][] getIntervals() {
        int[][] result = new int[map.size()][2];
        int i = 0;

        for (int start : map.keySet()) {
            result[i][0] = start;
            result[i][1] = map.get(start);
            i++;
        }

        return result;
    }
}