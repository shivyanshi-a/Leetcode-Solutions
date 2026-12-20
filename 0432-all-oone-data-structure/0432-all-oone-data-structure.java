class AllOne {

    class Node {
        int count;
        Set<String> keys;
        Node prev, next;

        Node(int count) {
            this.count = count;
            this.keys = new HashSet<>();
        }
    }

    private Map<String, Node> map;
    private Node head, tail;

    public AllOne() {
        map = new HashMap<>();

        head = new Node(0);
        tail = new Node(0);

        head.next = tail;
        tail.prev = head;
    }

    private Node insertAfter(Node prev, int count) {
        Node node = new Node(count);

        node.next = prev.next;
        node.prev = prev;

        prev.next.prev = node;
        prev.next = node;

        return node;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public void inc(String key) {
        if (!map.containsKey(key)) {
            Node first = head.next;

            if (first == tail || first.count != 1) {
                first = insertAfter(head, 1);
            }

            first.keys.add(key);
            map.put(key, first);
        } else {
            Node current = map.get(key);
            Node next = current.next;

            if (next == tail || next.count != current.count + 1) {
                next = insertAfter(current, current.count + 1);
            }

            next.keys.add(key);
            map.put(key, next);

            current.keys.remove(key);

            if (current.keys.isEmpty()) {
                remove(current);
            }
        }
    }

    public void dec(String key) {
        Node current = map.get(key);

        if (current.count == 1) {
            map.remove(key);
        } else {
            Node prev = current.prev;

            if (prev == head || prev.count != current.count - 1) {
                prev = insertAfter(current.prev, current.count - 1);
            }

            prev.keys.add(key);
            map.put(key, prev);
        }

        current.keys.remove(key);

        if (current.keys.isEmpty()) {
            remove(current);
        }
    }

    public String getMaxKey() {
        if (tail.prev == head) return "";
        return tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        if (head.next == tail) return "";
        return head.next.keys.iterator().next();
    }
}