package ch9_makeAtoB_lv0;

import java.util.HashMap;
import java.util.Map;

public class AtoBMaker {
	private int getResult(String before, String after) {
		Map<Character, Integer> map = new HashMap<>();
	
		for (char c : before.toCharArray()) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}
		}
		
		for (char c : after.toCharArray()) {
			if (map.containsKey(c)) {
				if (map.get(c) - 1 <= 0) {
					map.remove(c);
				} else {
					map.put(c, map.get(c) - 1);
				}
			} else {
				return 0;
			}
		}
		
		return 1;
	}

	public static void main(String[] args) {
		AtoBMaker maker = new AtoBMaker();
		System.out.println(maker.getResult("allpe", "apple"));
	}

}
