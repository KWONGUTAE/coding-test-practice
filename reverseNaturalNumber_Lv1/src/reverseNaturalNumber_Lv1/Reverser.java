package reverseNaturalNumber_Lv1;

public class Reverser {

	public static void main(String[] args) {
		int n = 12345;
		String strn = Long.toString(n);
		
		String reversed = new StringBuilder(strn).reverse().toString();
		
		char[] carr = reversed.toCharArray();
		
		int[] result = new int[carr.length];
		for (int i = 0; i < carr.length; i++) {
			result[i] = carr[i] - '0';
		}
	}
}
