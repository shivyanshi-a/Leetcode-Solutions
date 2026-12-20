class RandomizedCollection {

    private List<Integer> list;
    private Map<Integer, Set<Integer>> map;
    private Random random;

    public RandomizedCollection() {
        list = new ArrayList<>();
        map = new HashMap<>();
        random = new Random();
    }

    public boolean insert(int val) {
        boolean notPresent = !map.containsKey(val);

        map.putIfAbsent(val, new HashSet<>());
        map.get(val).add(list.size());

        list.add(val);

        return notPresent;
    }

    public boolean remove(int val) {
        if (!map.containsKey(val)) return false;

        int index = map.get(val).iterator().next();
        int lastIndex = list.size() - 1;
        int lastVal = list.get(lastIndex);

        map.get(val).remove(index);

        if (index != lastIndex) {
            list.set(index, lastVal);

            map.get(lastVal).remove(lastIndex);
            map.get(lastVal).add(index);
        }

        list.remove(lastIndex);

        if (map.get(val).isEmpty()) {
            map.remove(val);
        }

        return true;
    }

    public int getRandom() {
        return list.get(random.nextInt(list.size()));
    }
}