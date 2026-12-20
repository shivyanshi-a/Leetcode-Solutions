class Solution {
    public int findMaximumXOR(int[] nums) {
        Trie root = new Trie();

        for (int num : nums) {
            Trie node = root;

            for (int i = 30; i >= 0; i--) {
                int bit = (num >> i) & 1;

                if (bit == 0) {
                    if (node.zero == null) {
                        node.zero = new Trie();
                    }
                    node = node.zero;
                } else {
                    if (node.one == null) {
                        node.one = new Trie();
                    }
                    node = node.one;
                }
            }
        }

        int maxXor = 0;

        for (int num : nums) {
            Trie node = root;
            int currentXor = 0;

            for (int i = 30; i >= 0; i--) {
                int bit = (num >> i) & 1;

                if (bit == 0) {
                    if (node.one != null) {
                        currentXor |= (1 << i);
                        node = node.one;
                    } else {
                        node = node.zero;
                    }
                } else {
                    if (node.zero != null) {
                        currentXor |= (1 << i);
                        node = node.zero;
                    } else {
                        node = node.one;
                    }
                }
            }

            maxXor = Math.max(maxXor, currentXor);
        }

        return maxXor;
    }

    class Trie {
        Trie zero, one;
    }
}