package countPY_Lv1;

public class countPY {
	
	public static boolean solution(String s) {
		int ps = 0;
		int ys = 0;
		
		for (char c : s.toCharArray()) {
			switch (c) {
				case 'p', 'P' -> ps++;
				case 'y', 'Y' -> ps++;
			}
		}
		
		return ps == ys;
	}
	

	public static void main(String[] args) {
		String input = "Pyy";
		boolean result = solution(input);
		if (result) System.out.println("true");
		else System.out.println("false");
	}

}
