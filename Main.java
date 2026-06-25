import java.util.*;

class Main {
    public static void main(String[] args) {

        // 1. Define vertices
        String[] vertices = {
                "Liberal Arts", // 0
                "Student Services", // 1
                "Health Careers & Sciences", // 2
                "Health Technologies Center", // 3
                "Recreation Center", // 4
                "Technology Learning Center", // 5
                "Business & Technology", // 6
                "Theatre" // 7
        };

        // 2. Define edges based on campus map
        int[][] edges = {
                { 0, 1 }, { 1, 0 },

                { 1, 2 }, { 2, 1 },

                { 2, 3 }, { 3, 2 },

                { 2, 4 }, { 4, 2 },

                { 1, 5 }, { 5, 1 },

                { 5, 4 }, { 4, 5 },

                { 6, 5 }, { 5, 6 },

                { 6, 7 }, { 7, 6 },

                { 7, 0 }, { 0, 7 },

                { 6, 1 }, { 1, 6 }
        };

        // 3. Create graph
        UnweightedGraph<String> graph = new UnweightedGraph<>(vertices, edges);

        // 4. DFS from Business & Technology (vertex 6)
        UnweightedGraph<String>.SearchTree dfs = graph.dfs(6);

        // 5. Print search order
        System.out.println("DFS Search Order:");
        for (Integer v : dfs.getSearchOrder()) {
            System.out.println(graph.getVertex(v));
        }

        System.out.println();

        // 6. Print parent-child relationships
        System.out.println("Parent-Child Relationships:");

        for (int i = 0; i < graph.getSize(); i++) {
            int parent = dfs.getParent(i);

            if (parent != -1) {
                System.out.println(
                        graph.getVertex(parent)
                                + " -> "
                                + graph.getVertex(i));
            }
        }

        System.out.println();

        // 7. Print paths
        dfs.printPath(3);
        System.out.println();

        dfs.printPath(1);
        System.out.println();

        dfs.printPath(4);
        System.out.println();

        System.out.println();

        // 8. Print DFS tree
        dfs.printTree();
    }
}