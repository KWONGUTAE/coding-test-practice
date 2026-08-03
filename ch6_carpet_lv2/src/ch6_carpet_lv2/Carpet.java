package ch6_carpet_lv2;

public class Carpet {
	
	private int[] carpet(int brown, int yellow) {
		int num = brown / 2 - 2;
		int i = 1;
		for (; i < num; i++) {
			if (i * (num - i) == yellow) break;
		}
		int col = i + 2;
		int row = num - i + 2;
		
		return new int[] {row, col};
	}

	public static void main(String[] args) {
		Carpet c = new Carpet();
		int[] result = c.carpet(24, 24);
		System.out.printf("[%d, %d]", result[0], result[1]);
		
	}

}
