class Solution {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n = positions.length;
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        Arrays.sort(indices, (a, b) -> Integer.compare(positions[a], positions[b]));
        Deque<Integer> st = new ArrayDeque<>();
        for (int curr : indices) {
            if (directions.charAt(curr) == 'R') {
                st.push(curr);
            } else {
                while (!st.isEmpty() && healths[curr] > 0) {
                    int top = st.peek();

                    if (healths[top] < healths[curr]) {
                        healths[top] = 0;
                        st.pop();
                        healths[curr]--;
                    } else if (healths[top] > healths[curr]) {
                        healths[curr] = 0;
                        healths[top]--;
                    } else {
                        healths[curr] = 0;
                        healths[top] = 0;
                        st.pop();
                    }
                }
            }
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (healths[i] > 0) {
                list.add(healths[i]);
            }
        }
        return list;
    }
}