import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        int[] groupIndegree = new int[totalGroups];
        int[] itemIndegree = new int[n];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[i] != group[prev]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);
        if (groupOrder.size() != totalGroups) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            groupedItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        int[] answer = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                answer[index++] = item;
            }
        }

        return answer;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}