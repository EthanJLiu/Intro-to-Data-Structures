import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        Graph g;
        g = Graph.createGraph(new String[][] { {"U", "V", "2"}, {"U", "X", "1"}, {"V", "W", "3"},
        {"V", "X", "2"}, {"U", "W", "5"}, {"W", "Y", "1"},  {"X", "Y", "1"},  {"W", "X", "3"}, {"W", "Z", "5"}, {"Y", "Z", "2"} });
    //,
        //g.addNode("Z");
        g.printGraph();

        List<String[]> mst = g.minimumSpanningTree();
        for(String[] edge : mst) {
            for(String str : edge) {
                System.err.print(str + ", ");
            }
            System.out.println();
        }

        System.out.println(g.shortestDistance("V", "Z"));
        // g = new Graph();
        // System.out.println(g.addNode("0"));
        // System.out.println(g.addNode("1"));
        // System.out.println(g.addNode("2"));
        // System.out.println(g.addNode("3"));
        // System.out.println(g.addNode("4"));
        // System.out.println(g.addNode("5"));
        // System.out.println(g.addNode("6"));
        // System.out.println(g.addNode("7"));
        // System.out.println(g.addNode("8"));
        // System.out.println(g.addNode("9"));
        // System.out.println(g.addNode("10"));

        // g.addNode("a");
        // g.addNode("b");
        // g.addNode("c");
        // g.addNode("d");
        // g.addNode("e");
        // g.addNode("f");
        // g.addNode("g");

        // String[] toList = {"c", "g", "f", "d"};
        // int[] weightList = {5, 1, 20, 15};
        // int[] negativeWeightList = {-5, -6, 2, 9};
        // System.out.println();
        // System.out.println(g.addEdges("b", toList, weightList));
        // // //System.out.println(g.addEdges("0", toList, negativeWeightList));
        
        // g.addEdge("a", "g", 20);
        // g.addEdge("a", "d", 40);
        // // // System.out.println(g.addEdge("0", "1", 0));
        // // System.out.println();
        // // System.out.println(g.removeNode("9"));
        // // System.out.println(g.addEdge("0", "9", 0));
        
        // // System.out.println(g.addNode("9"));
        // // System.out.println(g.addEdge("0", "9", 0));
        // // System.out.println(g.addEdge("9", "0", 0));
        // // System.out.println(g.addEdge("0", "9", 0));

        // g.printGraph();
        // // System.out.print("2");
        // // System.out.print("3");


        

    
    }
}
