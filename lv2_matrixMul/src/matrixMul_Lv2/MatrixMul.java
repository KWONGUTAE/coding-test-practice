package matrixMul_Lv2;

public class MatrixMul {

	public static void main(String[] args) {
		int[][] arr1 = {{2, 3, 2}, {4, 2, 4}, {3, 1, 4}};
		int[][] arr2 = {{5, 4, 3}, {2, 4, 1}, {3, 1, 1}};
		int[][] result = new int[arr1.length][arr2[0].length];
		
		for (int i = 0; i < arr1.length; i++) {
			for (int j = 0; j < arr2[0].length; j++) {
				for (int k = 0; k < arr2[0].length; k++) {
					result[i][j] += arr1[i][k] * arr2[k][j];
				}
			}
		}
		
		for (int[] row: result) {
			for (int col: row) {
				System.out.printf("%d, ", col);
			}
			System.out.println();
		}
	}
}
