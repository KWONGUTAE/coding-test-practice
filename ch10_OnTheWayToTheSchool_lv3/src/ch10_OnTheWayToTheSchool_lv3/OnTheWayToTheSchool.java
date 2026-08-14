package ch10_OnTheWayToTheSchool_lv3;

import java.util.HashSet;
import java.util.Set;

public class OnTheWayToTheSchool {
	
	private int getWay(int m, int n, int[][] puddles) {
		int[][] result = new int[n + 1][m + 1];
		
		Set<Integer> set = new HashSet<>();
		for (int[] puddle : puddles) {
			set.add(1000 * puddle[0] + puddle[1]);
		}

		result[1][1] = 1;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= m; j++) {
				if (set.contains(1000 * j + i)) continue;
				
				int left = result[i][j - 1], top = result[i - 1][j];
				result[i][j] += left + top;
			}
		}
		
		return result[n][m] % 1000000007;
	}

	public static void main(String[] args) {
		OnTheWayToTheSchool way = new OnTheWayToTheSchool();
		int result = way.getWay(4, 3, new int[][] {{2, 2}});
		System.out.println(result);
	}

}
