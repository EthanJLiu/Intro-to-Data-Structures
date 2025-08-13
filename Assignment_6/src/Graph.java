import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.Comparator;

public class Graph{
    private class Vertex{
        private String id;
        private LinkedList<Edge> edges;
        private boolean done;
        private double cost;

        private Vertex(String id) {
            this.id = id;
            edges = new LinkedList<>();
        }
        //checks if a vertex has an edge
        private boolean hasEdge(Edge e) {
            for(int i = 0; i < edges.size(); i++)
                if (e.endNode == edges.get(i).endNode) 
                    return true;
            return false;
        }
        //returns an edge connected to a vertex
        private Edge getEdge(int end) {
            for(Edge e : edges) {
                if(e.endNode == end)
                    return e;
            }
            return null;
        }
    }

    private class Edge {
        private int endNode;
        private int cost;

        Edge(int endNode, int cost) {
            this.cost = cost;
            this.endNode = endNode;
        }

        Edge(int endNode) {
            cost = 0;
            this.endNode = endNode;
        }
        
        
    }

    private Vertex[] verticies;
    private int numVerticies;
    private int maxNum;

    public Graph() {
        numVerticies = 0;
        maxNum = 10;
        verticies = new Vertex[maxNum];
    }

    
    public boolean addNode(String id) {
        if (hasVertex(verticies, id))
            return false;

        //extends array size if # of verticies exceeds the array size
        if(numVerticies == maxNum) {
            maxNum *= 2;
            Vertex[] temp = new Vertex[maxNum];

            for(int i = 0; i < numVerticies; i++)
                temp[i] = verticies[i];

            verticies = temp;
        }

        verticies[numVerticies] = new Vertex(id);;
        numVerticies++;
        return true;
    }

    public boolean addEdge(String from, String to, int weight) {
        int fromVertexPos = idToIndex(from);
        int toVertexPos = idToIndex(to);

        if(weight < 0 || fromVertexPos < 0 || toVertexPos < 0)
            return false;

        Edge firstEdge = new Edge(toVertexPos, weight);

        if(verticies[fromVertexPos].hasEdge(firstEdge)) {
            return false;
        } else 
            verticies[fromVertexPos].edges.add(firstEdge);
        
        Edge secondEdge = new Edge(fromVertexPos, weight);
        verticies[toVertexPos].edges.add(secondEdge);

        return true;
    }

    public boolean addEdges(String from, String[] toList, int[] weightList) {
        boolean allAdded = true;
        if(!hasVertex(verticies, from)) return false;

        for(int i = 0; i<toList.length; i++) {
            int weightToUse;

            //if there are fewer weights than edges, set remaining weights to 0
            if(i >= weightList.length)  
                weightToUse = 0; 
            else 
                weightToUse = weightList[i];

            //skips the edge if the weight is negative or if the edge already exists
            if(addEdge(from, toList[i], weightToUse))
                continue;
            else
                allAdded = false;
        }
        return allAdded;
    }

    public boolean removeNode(String name) {
        int vertexToBeRemoved = idToIndex(name);
        if(vertexToBeRemoved == -1) return false;

        

        //deletes all edges going out of the vertex
        verticies[vertexToBeRemoved].edges = null;

        //deletes all edges going to the vertex
        for(int i = 0; i < numVerticies; i++) {
            if(i == vertexToBeRemoved) continue;

            for(int j = 0; j < verticies[i].edges.size(); j++) {
                if(verticies[i].edges.get(j).endNode == vertexToBeRemoved) {
                    verticies[i].edges.remove(j);
                    j--;
                }
            }
        }

        numVerticies--;
        //replaces the we want to remove with the last vertex in verticies so there are no gaps in the list.
        verticies[vertexToBeRemoved] = verticies[numVerticies];
        
        return true;
    }

    public static Graph createGraph(String[][] input) {
        Graph g = new Graph();
        for(int r = 0; r<input.length; r++) {
            Integer weightAsInteger = Integer.parseInt(input[r][2]);
            if(input[r].length != 3 || weightAsInteger < 0)
                return null;
            
            g.addNode(input[r][0]);
            g.addNode(input[r][1]);
            g.addEdge(input[r][0], input[r][1], weightAsInteger);
        }
        return g;
    }
    
    public boolean removeEdge(String from, String to) {
        int fromIndex = idToIndex(from);
        int toIndex = idToIndex(to);

        if(fromIndex == -1 || toIndex == -1) return false;

        if(!verticies[fromIndex].hasEdge(new Edge(toIndex)) || !verticies[toIndex].hasEdge(new Edge(fromIndex)))
            return false;
            
        for(int i = 0; i < verticies[toIndex].edges.size(); i++) {
            if(verticies[toIndex].edges.get(i).endNode == fromIndex) {
                verticies[toIndex].edges.remove(i);
                break;
            }
        }

        for(int i = 0; i < verticies[fromIndex].edges.size(); i++) {
            if(verticies[fromIndex].edges.get(i).endNode == toIndex) {
                verticies[fromIndex].edges.remove(i);
                break;
            }
        }
        
        return true;
    }

    public void printGraph() {
        for(int i = 0; i < numVerticies; i++) {
            String[] neighbors = new String[verticies[i].edges.size()];
            Iterator<Edge> iter = verticies[i].edges.iterator();
            System.out.print(verticies[i].id + " ");

            int currentEdgeIndex = 0;
            while(iter.hasNext()) {
                Edge currentEdge = iter.next();
                String neighbor = currentEdge.cost + " " + verticies[currentEdge.endNode].id;
                neighbors[currentEdgeIndex] = neighbor;
                currentEdgeIndex++;
            }
            sortNeighborsAlphabetically(neighbors);
            
            for(String neighbor : neighbors) {
                System.out.print(neighbor + " ");
            }

            System.out.println();
            
        }


    }
    
    public int shortestDistance(String from, String to) {
        if(!hasVertex(verticies, from) || !hasVertex(verticies, to)) return -1;

        PriorityQueue<Vertex> shortestPathCostVerticies = new PriorityQueue<>(new Comparator<Vertex>() {
            @Override
            public int compare(Vertex v1, Vertex v2) {
                return (int)v1.cost - (int)v2.cost; //reorganizes heap based on vertex cost
            }
        });

        Vertex[] finalizedNodes = new Vertex[numVerticies];
        Vertex source = verticies[idToIndex(from)];
        finalizedNodes[0] = source;
        source.cost = 0;
        int numFinalized = 1;
        
        //initialize starting node's neighbor's costs
        for(Vertex v : verticies) {
            if(v != null && finalizedNodes[0].id != v.id) {
                Edge e = v.getEdge(idToIndex(source.id));
                if(e != null) {
                    v.cost = e.cost;
                } else {
                    v.cost = Double.POSITIVE_INFINITY;
                }
                shortestPathCostVerticies.add(v);
            }
        }
        
        while(numFinalized != finalizedNodes.length) {
            Vertex minCostVertex = shortestPathCostVerticies.poll();
            System.out.println(minCostVertex.id);
            finalizedNodes[numFinalized] = minCostVertex;
            minCostVertex.done = true;
            numFinalized++;

            //updates the minimum costs of the neighbors
            for(Edge e : minCostVertex.edges) {
                Vertex neighbor = verticies[e.endNode];
                
                if(neighbor.done != true) {
                    neighbor.cost = Math.min(neighbor.cost, minCostVertex.cost + e.cost);
                    shortestPathCostVerticies.add(neighbor);        
                }
            }
        }

        Vertex finalNode = verticies[idToIndex(to)];

        if(finalNode.cost == Double.POSITIVE_INFINITY)
            return -1; //happens if no path was found
        else
            return (int)finalNode.cost;
    }

    public List<String[]> minimumSpanningTree() {
        if(disconnected()) return null;

        List<String[]> finalMST = new ArrayList<String[]>();

        PriorityQueue<Edge> shortestEdges = new PriorityQueue<>(new Comparator<Edge>() {
            @Override
            public int compare(Edge e1, Edge e2) {
                return e1.cost - e2.cost; //reorganizes heap based on Edge cost
            }
        });

        Vertex[] mst = new Vertex[numVerticies];
        Vertex startingVertex = verticies[0];
        startingVertex.done = true;
        mst[0] = startingVertex;
        int verticiesInTree = 1;

        for(Vertex v : mst) {
            if(v != null) {
                for(Edge e : v.edges) {
                    shortestEdges.add(e);
                }
            }
        }
        
        String nextSource = startingVertex.id;//keeps track of te ID

        while(verticiesInTree != mst.length) {
            Edge shortestEdge = shortestEdges.poll();
            
            Vertex endNode = verticies[shortestEdge.endNode];
            String[] edgeToBeAdded = {nextSource, endNode.id, shortestEdge.cost + ""};
            finalMST.add(edgeToBeAdded);
            mst[verticiesInTree] = verticies[shortestEdge.endNode];
            mst[verticiesInTree].done = true;
            verticiesInTree++;

            //updates the minimum costs of the neighbors
            for(Vertex v : mst) {
                if(v != null)
                for(Edge e : v.edges) {
                    if(!verticies[e.endNode].done)
                        shortestEdges.add(e);
                    if(shortestEdges.peek() == e)
                        nextSource = v.id;
                }
            }
        }
        
        return finalMST;
    }
    

    //Checks if the given id is in the given list of verticies
    private boolean hasVertex(Vertex[] nodes, String id) {
        for(int i = 0; i < nodes.length; i++)
            if (nodes[i] instanceof Vertex && nodes[i].id == id) 
                return true;
        return false;
    } 

    //finds the location of a given id in verticies
    private int idToIndex(String id) {
        for (int i = 0; i < numVerticies; i ++)
            if(verticies[i].id == id)
                return i;
        return -1;
    }

    private void sortNeighborsAlphabetically(String[] neighbors) {
        for(int j = 0; j < neighbors.length; j++) {
            for(int k = j + 1; k < neighbors.length; k++) {
                String currentNodeId = neighbors[j].substring(neighbors[j].indexOf(" ") + 1);
                String comparisonNodeId = neighbors[k].substring(neighbors[k].indexOf(" ") + 1);

                if(currentNodeId.compareTo(comparisonNodeId) > 0) {
                    String temp =  neighbors[j];
                    neighbors[j] = neighbors[k];
                    neighbors[k] = temp;
                }
            }
        }
    }

    private boolean disconnected() {
        for(Vertex v : verticies)
            if(v != null && v.edges.isEmpty())
                return true;
        return false;
    }   
}
