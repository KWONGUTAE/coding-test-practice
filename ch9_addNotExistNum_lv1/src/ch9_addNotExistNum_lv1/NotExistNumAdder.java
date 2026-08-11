package ch9_addNotExistNum_lv1;

import java.util.HashSet;
import java.util.Set;

public class NotExistNumAdder {
	
	private int solution(int[] input) {
		Set<Integer> set = new HashSet<>();		
		for (int i : input) {
			set.add(i);
		}
		
		int result = 0;
		for (int i = 0; i < 10; i++) {
			if (set.contains(i)) continue;
			result += i;
		}
		
		return result;
	}

	public static void main(String[] args) {
		NotExistNumAdder adder = new NotExistNumAdder();
		System.out.println(adder.solution(new int[] {5,8,4,0,6,7,9}));
	}

}
