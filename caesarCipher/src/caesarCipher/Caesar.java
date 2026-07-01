package caesarCipher;

public class Caesar {

	public static void main(String[] args) {
		String input = "a B z";
		int n = 4;
		
		
		char[] arr = input.toCharArray();
		
		StringBuilder str = new StringBuilder();

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] >= 'A' && arr[i] <= 'Z' || arr[i] >= 'a' && arr[i] <= 'z') {
				int offset = (Character.isUpperCase(arr[i])) ? 'A' : 'a';
				arr[i] = (char ) (((arr[i] + n - offset) % ('z' - 'a' + 1)) + offset);
			}
			str.append(arr[i]);
		}
		System.out.println(str.toString());
	}

}
