package pccp_os_lv3;

import java.util.Arrays;
import java.util.PriorityQueue;

public class OS {
	private static final int PRIORITY = 0;
	private static final int TIME = 1;
	private static final int LENGTH = 2;
	
	private long[] solution(int[][] programs) {
		
		Arrays.sort(programs, 
				(a, b) -> Integer.compare(a[TIME], b[TIME]));
		
		long[] result = new long[11];
		PriorityQueue<int[]> queue = new PriorityQueue<>(
				(a, b) -> {
					if (a[PRIORITY] == b[PRIORITY]) {
						return Integer.compare(a[TIME], b[TIME]);
					}
					return Integer.compare(a[PRIORITY], b[PRIORITY]);
				});
		
		
		int time = 0;
		int idx = 0;
		int n = programs.length;
		
		while(idx < n) {
			while(idx < n && programs[idx][TIME] <= time) {
				queue.add(programs[idx++]);
			}

			if (!queue.isEmpty()) {
				int[] program = queue.poll();
				result[program[PRIORITY]] += time - program[TIME];
				time += program[LENGTH];
			} else {
				time++;
			}
		}
		
		while(!queue.isEmpty()) {
			int[] program = queue.poll();
			result[program[PRIORITY]] += time - program[TIME];
			time += program[LENGTH];
		}
		
		result[0] = time;
		
		return result;
	}

	public static void main(String[] args) {
		OS os = new OS();
		int[][] programs = new int[][] {{2, 0, 10},{1, 5, 5},{3, 5, 3},{3, 12, 2}};
		long[] result = os.solution(programs);
		
		for (long r : result) {
			System.out.printf("%d, ", r);
		}
 	}

}
