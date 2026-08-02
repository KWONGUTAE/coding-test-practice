package lv2_dictionary;

import java.util.ArrayList;
import java.util.List;

public class Dictionary {
	private static final char[] CHARS = "AEIOU".toCharArray();
	private void generate(String word, List<String> words) {
		words.add(word);
		
		if (word.length() == 5) return;
		
		// 점화식 구현
		for (char c : CHARS) {
			generate(word + c, words);
		}
	}
	
	public int solution(String word) {
		List<String> words = new ArrayList<>();
		generate("", words);
		return words.indexOf(word);
	}

	public static void main(String[] args) {
		Dictionary d = new Dictionary();
		System.out.println(d.solution("EIO"));
	}

}
