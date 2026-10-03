package pccp2_CafeExpansion_lv2;

import java.util.Queue;
import java.util.LinkedList;


public class CafeExpansion {
	
	private int solution(int[] menu, int[] order, int k) {
		int clearTime = 0;
		int cycleTime = 0;
		int max = 0;
		int number = 0;
		
		Queue<Integer> queue = new LinkedList<>();
		
		for (int o : order) {
			clearTime += menu[o];
			queue.add(clearTime);
			number += 1;
			if (number > max) max = number;
			
			cycleTime += k;
			
			while (!queue.isEmpty() && queue.peek() <= cycleTime) {
				queue.poll();
				number -= 1;
			}
		}
		
		return max;
	}

	public static void main(String[] args) {
		CafeExpansion ce = new CafeExpansion();
		int[] menu = new int[] {5};
		int[] order = new int[] {0,0,0,0,0,0,0};
		int k = 4;
		int result = ce.solution(menu, order, k);
		
		System.out.println(result);
	}

}
