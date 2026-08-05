package ch7_pickTwoNumPlus_lv1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class TwoNumberAdder {
	private int[] getNumber(int[] input, Set<Integer> result) {
		for (int i = 0; i < input.length; i++) {
			for (int j = i + 1; j < input.length; j++) {
				if (i != j) {
					result.add(input[i] + input[j]);
				}
			}
		}
		
		return result.stream().mapToInt(Integer::intValue).sorted().toArray();
	}

	public static void main(String[] args) {
		TwoNumberAdder t = new TwoNumberAdder();
		Set<Integer> result = new HashSet<>();
		int[] input = new int[] {5, 0, 2, 7};
		
		t.getNumber(input, result);
		for (int i : result) {
			System.out.printf("%d ", i);
		}
	}

}
