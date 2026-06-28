package triangleSnail;

public class triangleSnail {

	public static void main(String[] args) {
		final int[] dx = {0, 1, -1};
		final int[] dy = {1, 0, -1};
		int n = 5;
		int[][] triangle = new int[n][n];
		int x = 0, y = 0, d = 0;
		int v = 1;
		
		while(true) {
			triangle[y][x] = v++;
			int nx = x + dx[d];
			int ny = y + dy[d];
			if (nx == n || ny == n || nx == -1 || ny == -1 || triangle[ny][nx] != 0) {
				d = (d + 1) % 3;
				nx = x + dx[d];
				ny = y + dy[d];
				if (nx == n || ny == n || nx == -1 || ny == -1 || triangle[ny][nx] != 0) break;
			}
			x = nx;
			y = ny;
		}

			
		int[] arr = new int[v - 1];
		int idx = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j <= i; j++) {
				arr[idx++] = triangle[i][j];
			}
		}
		
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + ", ");
		}
	}

}
