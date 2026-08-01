package lv1_wordToNum;

public class convertor {
	public static final String[] words = {
		"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"
	};
	
	private static String convert(String s) {
		for (int i = 0; i < words.length; i++) {
			s = s.replace(words[i], Integer.toString(i));
		}
		
		return s;
	}

	public static void main(String[] args) {
		String s = "one4seveneight";
		System.out.println(convert(s));
	}
}
