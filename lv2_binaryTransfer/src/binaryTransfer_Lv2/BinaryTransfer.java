package binaryTransfer_Lv2;

public class BinaryTransfer {
	
	public static int[] solution(String s) {
		int loop = 0;
		int removed = 0;
		
		while (!s.equals("1")) {
			int zeros = countZeros(s);
			loop += 1;
			removed += zeros;
			
			int ones = s.length() - zeros;
			s = Integer.toString(ones, 2);
		}
		
		return new int[] { loop, removed };
	}
	
	private static int countZeros(String s) {
		int zeros = 0;
		for (char c : s.toCharArray()) {
			if (c == '0') zeros++;
		}
		
		return zeros;
	}

	public static void main(String[] args) {
		String input = "110010101001";
		
		int[] result = solution(input);
		System.out.println("[" + result[0] + ", " + result[1] + "]");
	}
}
