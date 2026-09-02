package ch11_jewelShopping_lv3;

import java.util.*;

public class JewelShopping {
	
	public int[] solution(String[] gems) {
	    int kinds = new HashSet<>(Arrays.asList(gems)).size();
	    int n = gems.length;
	    
	    Map<String, Integer> map = new HashMap<>();
	    int[] result = {1, n};
	    int bestLength = n;
	    int start = 0;
	    
	    for (int end = 0; end < n; end++) {
	    	map.put(gems[end], map.getOrDefault(gems[end], 0) + 1);
	    	
	    	while(map.size() == kinds) {
	    		if (bestLength > end - start) {
	    			bestLength = end - start;
	    			result = new int[] { start + 1, end + 1 };
	    		}
	    		
	    		String front = gems[start++];
	    		map.put(front, map.get(front) - 1);
	    		if (map.get(front) == 0) map.remove(front);
	    	}
	    }
	    
	    return result;
	}

	public static void main(String[] args) {
		JewelShopping js = new JewelShopping();
		String[] jems = new String[] {"DIA", "RUBY", "RUBY", "DIA", "DIA", "EMERALD", "SAPPHIRE", "DIA"};
		int[] result = js.solution(jems);
		
		System.out.print("[");
		for(int r : result) {
			System.out.printf("%d ", r);
		}
		System.out.print("]");
	}

}
