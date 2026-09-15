package ch12_gameMapMinDistance_lv3;

import java.util.LinkedList;
import java.util.Queue;

public class GameMapMinDistance {
	
	private class Point {
		int x, y, distance;
		
		private Point(int x, int y, int distance) {
			this.x = x;
			this.y = y;
			this.distance = distance;
		}
	};
	
	private int solution(int[][] maps) {
		int m = maps.length;
		int n = maps[0].length;
		
		Point point = new Point(0, 0, 1);
		
		int[] dirX = {0, 1, 0, -1};
		int[] dirY = {-1, 0, 1, 0};
		
		boolean[][] visited = new boolean[m][n];
		
		Queue<Point> queue = new LinkedList<>();
		queue.add(point);
		visited[0][0] = true;
		
		while(!queue.isEmpty()) {
			Point curr = queue.poll();
			
			if (curr.x == n - 1 && curr.y == m - 1) {
				return curr.distance;
			}
			
			for (int i = 0; i < 4; i++) {
				int nextX = curr.x + dirX[i];
				int nextY = curr.y + dirY[i];
				
				if (nextX > -1 && nextY > -1 && nextX < n && nextY < m 
						&& visited[nextX][nextY] == false
						&& maps[nextX][nextY] == 1) {
					visited[nextX][nextY] = true;
					queue.add(new Point(nextX, nextY, curr.distance + 1));
				}
			}
		}
		
		return -1;
	};
   
    public static void main(String[] args) {
        GameMapMinDistance gmmd = new GameMapMinDistance();
        int[][] maps = new int[][] {
            {1, 0, 1, 1, 1}, 
            {1, 0, 1, 0, 1}, 
            {1, 0, 1, 1, 1}, 
            {1, 1, 1, 0, 1}, 
            {0, 0, 0, 0, 1}
        };
        int result = gmmd.solution(maps);
        System.out.println(result);
    };
}
