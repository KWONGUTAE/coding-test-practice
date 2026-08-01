package caesarCipher;

public class Caesar {
	
	private static char pushed(char origin, int n) {
		if (origin >= 'A' && origin <= 'Z' || origin >= 'a' && origin <= 'z') {
			int offset = (Character.isUpperCase(origin)) ? 'A' : 'a';
			origin = (char ) push(origin, n, offset);
		}
		return origin;
	}
	
	private static int push(char origin, int n, int offset) {
		int divider = 'z' - 'a' + 1;
		return ((origin + n - offset) % divider) + offset;
	}

	public static void main(String[] args) {
		String input = "a B z";
		int n = 4;
		StringBuilder str = new StringBuilder();

		for (int i = 0; i < input.length(); i++) {
			char now = input.charAt(i);
			str.append(pushed(now, n));
		}
		System.out.println(str.toString());
	}
}
