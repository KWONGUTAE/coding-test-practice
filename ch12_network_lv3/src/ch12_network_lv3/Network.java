package ch12_network_lv3;

import java.util.LinkedList;
import java.util.Queue;
import java.util.stream.IntStream;

public class Network {
	
	private void bfs(int start, int n, int[][] computers, boolean[] visited) {
		Queue<Integer> queue = new LinkedList<>();
		queue.add(start);
		visited[start] = true;
		
		while(!queue.isEmpty()) {
			int node = queue.poll();
			visited[node] = true;
			for(int j = 0; j < n; j++) {
				if (computers[node][j] == 1 && !visited[j]) {
					queue.add(j);
				}
			}
		}
	}
	
	private int solution(int n, int[][] computers) {
		boolean[] visited = new boolean[n];
		int result = 0;
		
		for(int i = 0; i < n; i++) {
			if(visited[i]) continue;
			bfs(i, n, computers, visited);
			result++;
		}

		
		return result;
	}

	public static void main(String[] args) {
		Network network = new Network();
		int n = 3;
		int[][] computers = new int[][] {{1, 1, 0}, {1, 1, 1}, {0, 1, 1}};
		int result = network.solution(n, computers);
		System.out.println(result);
	}

}
