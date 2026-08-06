package ch7_stringAsc_lv1;

import java.util.Arrays;

public class StringAsc {
	
	private String toAsc(String input) {
		char[] divided = input.toCharArray();
		char[] lower = new char[input.length()];
		char[] upper = new char[input.length()];
		
		int lowerIndex = 0;
		int upperIndex = 0;

		for(char c : divided) {
			if (Character.isLowerCase(c)) {
				lower[lowerIndex++] = c;
			} else {
				upper[upperIndex++] = c;
			}
		}
		
		Arrays.sort(lower);
		Arrays.sort(upper);
				
		return String.valueOf(lower) + String.valueOf(upper);		
	}

	public static void main(String[] args) {
		String str = "Zbdcefg";
		StringAsc sd = new StringAsc();
		System.out.println(sd.toAsc(str));
	}

}
