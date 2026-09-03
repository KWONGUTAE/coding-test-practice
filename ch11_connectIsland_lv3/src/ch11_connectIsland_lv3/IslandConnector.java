package ch11_connectIsland_lv3;

import java.util.Arrays;
import java.util.Comparator;

public class IslandConnector {
	
	public static class Node {
		private int depth = 1;
		private Node parent = null;
		
		public boolean isConnection(Node o) {
			return root() == o.root();
		}
		
		public void merge(Node o) {
			
			Node root1 = this.root();
			Node root2 = o.root();
			
			
			if (root1.depth > root2.depth) {
				o.parent = root1;
			} else if (root1.depth < root2.depth) {
				this.parent = root2;
			} else {
				this.parent = root2;
				o.depth += 1;
			}
		}
		
		private Node root() {
			if (parent == null) return this;
			return parent.root();
		}
	}
	
	public static class Edge {
		private final int u;
		private final int v;
		private final int cost;
		
		public Edge(int u, int v, int cost) {
			this.u = u;
			this.v = v;
			this.cost = cost;
		}
	}
	
	private int solution(int[][] costs, int n) {
		Edge[] edges = Arrays.stream(costs)
				.map(edge -> new Edge(edge[0], edge[1], edge[2]))
				.sorted(Comparator.comparing(e -> e.cost))
				.toArray(Edge[]::new);
		
		
		Node[] nodes = new Node[n];
		for (int i = 0; i < n; i++) {
			nodes[i] = new Node();
		}
		
		int result = 0;
		
		for (Edge edge : edges) {
			int u = edge.u;
			int v = edge.v;
			
			if (!nodes[u].isConnection(nodes[v])) {
				nodes[u].merge(nodes[v]);
				result += edge.cost;
			}
		}
		
		return result;
	}
	
	

	public static void main(String[] args) {
		int[][] costs = new int[][] {{0, 1, 1}, {0, 2, 2}, {1, 2, 5}, {1, 3, 1}, {2, 3, 8}};
		int n = 4;
		IslandConnector ic = new IslandConnector();
		int result = ic.solution(costs, n);
		
		System.out.println(result);
	}

}
