package pccp_lonerAlphabet_lv1;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class LonerAlphabet {
	private String solution(String input) {
		Map<Character, Integer> map = new HashMap<>();
		StringBuilder sb = new StringBuilder();
		
		char pre = ' ';
		for (char c : input.toCharArray()) {
			if (c != pre) {
				map.put(c, map.getOrDefault(c, 0) + 1);
				pre = c;
			}
		}
		
		Set<Character> set = map.keySet();
		set.stream().sorted();
		
		for (char c : set) {
			if (map.get(c) > 1) sb.append(c);
		}
		
		if (sb.length() == 0) {
			return "N";
		} else {
			return sb.toString();	
		}
	}
	
	private String solution2(String input) {
		StringBuilder sb = new StringBuilder();
		input = "." + input + ".";
		
		for (char c = 'a'; c <= 'z'; c++) {
			if (input.split(c + "+").length < 3) continue;
			sb.append(c);
		}
		
		return sb.toString();
	}

	public static void main(String[] args) {
		LonerAlphabet la = new LonerAlphabet();
		String input = "eeddee";
		String output = la.solution2(input);
		System.out.println(output);
	}
}
