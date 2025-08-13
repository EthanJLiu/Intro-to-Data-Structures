import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Before;
import org.junit.Test;

public class GraphTest {
    
    @Test
    public void testAddingNodes() {
        Graph g = new Graph();
        assertEquals(true, g.addNode("a"));
        g.addNode("b");
        g.addNode("c");
        g.addNode("d");
        g.addNode("e");
        g.addNode("f");
        g.addNode("g");
        g.addNode("h");
        g.addNode("i");
        g.addNode("j");
        assertEquals(true, g.addNode("k"));;
        assertEquals(false, g.addNode("a"));
    }

    @Test
    public void testAddingSingleEdges() {
        Graph g = new Graph();
        g.addNode("a");
        g.addNode("b");
        g.addNode("c");

        assertEquals(true, g.addEdge("a", "b", 20));
        assertEquals(false, g.addEdge("b", "a", 20));
        assertEquals(false, g.addEdge("b", "d", 20));
        assertEquals(false, g.addEdge("b", "c", -20));
    }

    @Test
    public void testAddingMultipleEdges() {
        Graph g = new Graph();
        g.addNode("a");
        g.addNode("b");
        g.addNode("c");
        g.addNode("d");
        g.addNode("e");
        g.addNode("f");
        g.addNode("g");
        g.addNode("h");
        g.addNode("i");
        g.addNode("j");

        String[] toList1 = {"b", "c", "d", "e"};
        String[] toList2 = {"f", "g", "h", "i"};
        int[] weightList = {5, 1, 20, 0};
        int[] negativeWeightList = {-5, -6, 2};
        assertEquals(true, g.addEdges("a", toList1, weightList));
        assertEquals(false, g.addEdge("a", "b", 20));

        assertEquals(false, g.addEdges("a", toList2, negativeWeightList));
        assertEquals(true, g.addEdge("a", "f", 20));
        assertEquals(false, g.addEdge("a", "e", 20));
        assertEquals(false, g.addEdge("a", "i", 20));


    }

    @Test
    public void removingNodesAndEdges() {
        Graph g = new Graph();
        g.addNode("a");
        g.addNode("b");
        g.addNode("c");
        g.addNode("d");
        g.addNode("e");

        assertEquals(true, g.removeNode("c"));
        assertEquals(true, g.removeNode("d"));
        assertEquals(false, g.removeNode("c"));
        assertEquals(false, g.removeNode("abc"));

        g.addEdge("a", "b", 20);
        g.addEdge("a", "d", 20);
        g.addEdge("a", "e", 20);

        assertEquals(true, g.removeEdge("a", "e"));
        assertEquals(false, g.removeEdge("a", "e"));
        g.removeNode("a");
        assertEquals(false, g.removeEdge("a", "d"));
    }

    @Test
    public void graphTraversals() {
        String[][] exampleGraph = new String[][] { {"U", "V", "2"}, {"U", "X", "1"}, {"V", "W", "3"},
        {"V", "X", "2"}, {"U", "W", "5"}, {"W", "Y", "1"}, {"W", "Z", "5"}, {"X", "Y", "1"}, {"Y",
        "Z", "2"}, {"W", "X", "3"} };
        Graph g1 = Graph.createGraph(exampleGraph);
        assertNotNull(g1);

        assertEquals(1, g1.shortestDistance("U", "X"));
        assertEquals(2, g1.shortestDistance("X", "W"));
        assertEquals(3, g1.shortestDistance("X", "Z"));

        //This(among other test cases) does not work, and I don't know why, but the more I try to fix it, the more it breaks,
        //and the assignment is due, so I don't have time :(
        assertEquals(5, g1.shortestDistance("V", "Z")); 
        
    }

   
}
