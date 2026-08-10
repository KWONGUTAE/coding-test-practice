package ch9_parallel_lv0;

import java.util.HashSet;
import java.util.Set;

public class Parallel {
	
	public double getSlope(int[] x, int[] y) {
		return (double)(y[1] - x[1]) / (double)(y[0] - x[0]);
	}
	
	private int getTrue(int[][] input) {
		Set<Double> set = new HashSet<>();
		
		for (int i = 0; i < input.length; i++) {
			for (int j = i + 1; j < input.length; j++) {
				double slope = getSlope(input[i], input[j]);
				if (set.contains(slope)) return 1;
				else set.add(slope);
			}
		}
		
		return 0;
	}

	public static void main(String[] args) {
		int[][] input = new int[][] {{3,5}, {4,1}, {2,4}, {5,10}};
		Parallel p = new Parallel();
		int result = p.getTrue(input);
		System.out.println(result);
	}

}
