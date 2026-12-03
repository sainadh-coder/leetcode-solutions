class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Give every ungrouped item its own unique group
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Items belonging to each group
        List<List<Integer>> groupItems = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        // Item graph and group graph
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Build graphs
        for (int i = 0; i < n; i++) {

            for (int before : beforeItems.get(i)) {

                // Item dependency: before -> i
                itemGraph.get(before).add(i);
                itemIndegree[i]++;

                // If they belong to different groups,
                // create a group dependency
                if (group[before] != group[i]) {
                    groupGraph.get(group[before]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topologically sort groups
        List<Integer> sortedGroups = topoSort(
            groupGraph,
            groupIndegree
        );

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Topologically sort items
        List<Integer> sortedItems = topoSort(
            itemGraph,
            itemIndegree
        );

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // Put sorted items into their respective groups
        List<List<Integer>> orderedGroups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            orderedGroups.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            orderedGroups.get(group[item]).add(item);
        }

        // Construct final answer according to group order
        int[] ans = new int[n];
        int index = 0;

        for (int g : sortedGroups) {
            for (int item : orderedGroups.get(g)) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    private List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree
    ) {

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            int current = queue.poll();
            result.add(current);
            for (int next : graph.get(current)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return result;
    }
}