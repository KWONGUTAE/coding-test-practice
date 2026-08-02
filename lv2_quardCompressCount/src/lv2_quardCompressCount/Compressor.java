package lv2_quardCompressCount;

public class Compressor {
	private static final int[][] arr = {{1,1,0,0},{1,0,0,0},{1,0,0,1},{1,1,1,1}};
	private static final int[][] arr2 = {{1,1,1,1,1,1,1,1},
										{0,1,1,1,1,1,1,1},
										{0,0,0,0,1,1,1,1},
										{0,1,0,0,1,1,1,1},
										{0,0,0,0,0,0,1,1},
										{0,0,0,0,0,0,0,1},
										{0,0,0,0,1,0,0,1},
										{0,0,0,0,1,1,1,1}};

	public class Solution {
		int zero = 0;
		int one = 0;
	}
	
	private Solution compress(int offsetX, int offsetY, int size) {
		Solution sol = new Solution();
		if (size == 1) {
			if (arr2[offsetY][offsetX] == 1) sol.one++;
			else sol.zero++;
			return sol;
		}
		
		int flag = 0;
		for (int i = offsetY; i < offsetY + size; i++) {
			for (int j = offsetX; j < offsetX + size; j++) {
				if (arr2[offsetY][offsetX] != arr2[i][j]) {
					flag = 1; break;
				}
			}
		}
		
		if (flag == 1) {
			Solution sol1 = compress(offsetX, offsetY, size / 2);
			Solution sol2 = compress(offsetX + size / 2, offsetY, size / 2);
			Solution sol3 = compress(offsetX, offsetY + size / 2, size / 2);
			Solution sol4 = compress(offsetX + size / 2, offsetY + size / 2, size / 2);
			Solution sum = new Solution();
			sum.one = sol1.one + sol2.one + sol3.one + sol4.one;
			sum.zero = sol1.zero + sol2.zero + sol3.zero + sol4.zero;
			return sum;
		} else {
			if (arr2[offsetY][offsetX] == 1) sol.one++;
			else sol.zero++;
			return sol;
		}
	}

	public static void main(String[] args) {
		Compressor c = new Compressor();
		Solution result = c.compress(0, 0, arr2.length);
		
		System.out.println("[" + result.zero + "," + result.one + "]");
	}

}
