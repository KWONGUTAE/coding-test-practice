package ch7_digitTriangle_lv3;

public class DigitTriangle {
	private int getMax(int[][] triangle) {
		int length = triangle.length;
		for (int i = triangle.length - 1; i > 0; i--) {
			for (int j = triangle[i].length - 1; j > 0; j--) {
				int max = Math.max(triangle[i - 1][j - 1] + triangle[i][j]
						, triangle[i - 1][j - 1] + triangle[i][j - 1]);
				triangle[i - 1][j - 1] = max;
			}
		}
		
		return triangle[0][0];
	}

	public static void main(String[] args) {
		DigitTriangle dt = new DigitTriangle();
		int[][] triangle = new int[][] {{7}, {3, 8}, {8, 1, 0}, {2, 7, 4, 4}, {4, 5, 2, 6, 5}};
		System.out.println(dt.getMax(triangle));
	}

}
