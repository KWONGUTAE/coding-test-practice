package ch12_surveillanceCamera_lv3;

import java.util.Arrays;


public class SurveillanceCamera {
	private int solution(int[][] routes) {
		Arrays.sort(routes, (a, b) -> Integer.compare(a[1], b[1]));
		
		int last = Integer.MIN_VALUE;
		
		int count = 0;
		for (int[] route : routes) {
			if (last >= route[0] && last <= route[1]) continue;
			count++;
			last = route[1];
		}
		
		return count;
	}
	
	public static void main(String[] args) {
		SurveillanceCamera sc = new SurveillanceCamera();
		int[][] routes = new int[][] {{-20, -15}, {-14, -5}, {-18, -13}, {-5, -3}};
		int result = sc.solution(routes);
		System.out.println(result);
	}

}
