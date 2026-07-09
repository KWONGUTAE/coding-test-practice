package ternarySystemFlippingOver;

public class Flipper {
	
	private static String getTernary(int num) {
		StringBuilder value = new StringBuilder();
		while(num > 0) {
			value.append(num % 3);
			num /= 3;
		}
		value.reverse();
		return value.toString();
	}
	
	private static String getReverse(String str) {
		StringBuilder reverseStr = new StringBuilder();
		
		for (int i = str.length() - 1; i >= 0; i--) {
			reverseStr.append(str.charAt(i));
		}
		
		return reverseStr.toString();
	}
	
	private static int getDecimal(String str) {
		
		int count = 0;
		int via = 0;
		int power = 0;
		int total = 0;
		for (int i = str.length() - 1; i >= 0; i--) {
			via = str.charAt(i) - '0';
			for (int j = 0; j < count; j++) {
				power += 3;
			}
			if (power > 0) via *= power;
			total += via;
			count++;
		}
		
		return total;
	}

	public static void main(String[] args) {
		int input = 45;
		
		String ternary = getTernary(input);
		String reverseTernary = getReverse(ternary);
		int decimal = getDecimal(reverseTernary);
		System.out.println(decimal);
	}

}
