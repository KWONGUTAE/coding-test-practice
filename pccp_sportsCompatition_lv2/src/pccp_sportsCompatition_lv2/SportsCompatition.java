package pccp_sportsCompatition_lv2;

import java.util.Map;
import java.util.Arrays;
import java.util.HashMap;


public class SportsCompatition {
	private final Map<String, Integer> map = new HashMap<>();
	
	private String toString(int sport, boolean[] used) {
		return "" + sport + Arrays.toString(used);
	}
	
	private int search(int[][] ability, boolean[] used, int sport) {
		if (sport == ability[0].length) return 0;
		String memKey = toString(sport, used);
		if (map.containsKey(memKey)) return map.get(memKey);
 		
		 int best = 0;

		 for (int i = 0; i < ability.length; i++) {
			 if (used[i]) continue;
			 
			 used[i] = true;
			 best = Math.max(best, ability[i][sport] + search(ability, used, sport + 1));
			 used[i] = false;
		 }
		 
		 map.put(memKey, best);
		 return best;
	}
	
	private int solution(int[][] ability) {
		return search(ability, new boolean[ability.length], 0);		
	}

	public static void main(String[] args) {
		SportsCompatition sc = new SportsCompatition();
		int[][] ability = new int[][] {{40, 10, 10},
										{20, 5, 0},
										{30, 30, 30},
										{70, 0, 70},
										{100, 100, 100}};
										
		int result = sc.solution(ability);
		System.out.println(result);
	}

}
