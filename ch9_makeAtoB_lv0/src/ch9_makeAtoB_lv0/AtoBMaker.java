package ch9_makeAtoB_lv0;

import java.util.HashMap;
import java.util.Map;

public class AtoBMaker {
	private Map<Character, Integer> toMap(String word) {
		Map<Character, Integer> map = new HashMap<>();
	
		for (char c : word.toCharArray()) {
			map.putIfAbsent(c, 0);
			map.put(c, map.get(c) + 1);
		}		
		return map;
	}
	
	private int solution(String before, String after) {
		return toMap(before).equals(toMap(after)) ? 1 : 0;
	}

	public static void main(String[] args) {
		AtoBMaker maker = new AtoBMaker();
		System.out.println(maker.solution("allpe", "apple"));
	}

}
