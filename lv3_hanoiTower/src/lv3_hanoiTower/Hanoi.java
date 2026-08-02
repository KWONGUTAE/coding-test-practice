package lv3_hanoiTower;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Hanoi {
	private void hanoi(int n, int src, int dst, List<int[]> process) {
		if (n == 1) {
			process.add(new int[] {src, dst});
			return;
		}
		
		int empty = 6 - src - dst;
		
		hanoi(n - 1, src, empty, process);
		hanoi(1, src, dst, process);
		hanoi(n - 1, empty, dst, process);
	}
	
	public int[][] soultion(int n) {
		List<int[]> process = new ArrayList<>();
		hanoi(n, 1, 3, process);
		return process.toArray(new int[0][]);
	}

	public static void main(String[] args) {
	    Hanoi h = new Hanoi();
	    int[][] result = h.soultion(4);
	    
	    System.out.println(Arrays.deepToString(result));
	}

}
