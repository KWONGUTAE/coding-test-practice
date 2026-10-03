package pccp2_TreasureHunt_lv3;

import java.util.*;

public class TreasureHunt {
	
	private static final int dirX[] = {0, 1, 0, -1};
	private static final int dirY[] = {1, 0, -1, 0};
	
	private static class State {
		private final int x;
		private final int y;
		private final int canJump;
		private final int step;
		
		public State(int x, int y, int canJump, int step) {
			this.x = x;
			this.y = y;
			this.canJump = canJump;
			this.step = step;
		}
	}

	
	private int solution(int n, int m, int[][] hole) {
		Queue<State> queue = new LinkedList<>();
		boolean[][] map = new boolean[m][n];
		for (boolean[] row: map) {
			Arrays.fill(row, true);
		}
		for (int[] h: hole) {
			int x = h[0] - 1;
			int y = h[1] - 1;
			map[y][x] = false;
		}
		
		boolean[][][] isVisited = new boolean[m][n][2];
		
		queue.add(new State(0,0,1,0));
		isVisited[0][0][1] = true;
		
		while (!queue.isEmpty()) {
			State s = queue.poll();
			
			if (s.x == n - 1 && s.y == m - 1) {
				return s.step;
			}
			
			for (int i = 0; i < 4; i++) {
				int nx = s.x + dirX[i];
				int ny = s.y + dirY[i];
				
				if (nx < 0 || ny < 0 || nx >= n || ny >= m) {
					continue;
				}

				if (!map[ny][nx]) {
					continue;
				}
				
				if (map[ny][nx]) {
					if (isVisited[ny][nx][s.canJump]) {
						continue;
					}
					
					isVisited[ny][nx][s.canJump] = true;
					queue.add(new State(nx, ny, s.canJump, s.step + 1));
				}
				
				if (s.canJump != 1) {
					continue;
				}
				
				int nnx = nx + dirX[i];
				int nny = ny + dirY[i];
				
				if (nnx < 0 || nny < 0 || nnx >= n || nny >= m) {
					continue;
				}

				if (!map[nny][nnx]) {
					continue;
				}
				
				if (isVisited[nny][nnx][0]) {
					continue;
				}
				isVisited[nny][nnx][0] = true;
				queue.add(new State(nnx, nny, 0, s.step + 1));
			}
		}
		return -1;

	}

	public static void main(String[] args) {
		TreasureHunt th = new TreasureHunt();
		int n = 5, m = 4;
		int[][] hole = new int[][] {{1,4},{2,1},{2,2},{2,3},{2,4},{3,3},{4,1},{4,3},{5,3}};
		
		int result = th.solution(n, m, hole);
		
		System.out.println(result);
	}

}
