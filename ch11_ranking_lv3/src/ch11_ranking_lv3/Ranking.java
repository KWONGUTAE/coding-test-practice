package ch11_ranking_lv3;

import java.util.ArrayList;
import java.util.List;

public class Ranking {
	public static final int WINNER = 0, LOSER = 1;
	
	private int countForward(int u, boolean[][] graph, boolean[] isVisited) {
		int count = 1;
		
		for (int v = 0; v < graph.length; v++) {
			if (!graph[u][v] || isVisited[v]) continue;
			isVisited[v] = true;
			count += countForward(v, graph, isVisited);
		}
		
		return count;
	}
	
	private int countBackward(int u, boolean[][] graph, boolean[] isVisited) {
		int count = 1;
		
		for (int v = 0; v < graph.length; v++) {
			if (!graph[v][u] || isVisited[v]) continue;
			isVisited[v] = true;
			count += countForward(v, graph, isVisited);
		}
		
		return count;
	}
	
	private int solution(int[][] results, int n) {
		boolean[][] graph = new boolean[n][n];
		for (int[] edge : results) {
			int u = edge[0] - 1;
			int v = edge[1] - 1;
			graph[u][v] = true;
		}
		
		int count = 0;
		for (int u = 0; u < n; u++) {
			int wins = countForward(u, graph, new boolean[n]) - 1;
			int loses = countBackward(u, graph, new boolean[n]) - 1;
			if (wins + loses + 1 == n) count++;
		}
		return count;
	}

	public static void main(String[] args) {
		
		int n = 5;
		int[][] results = new int[][] {{4, 3}, {4, 2}, {3, 2}, {1, 2}, {2, 5}};
		Ranking ranking = new Ranking();
		int result = ranking.solution(results, n);
		
		System.out.println(result);

	}

}
