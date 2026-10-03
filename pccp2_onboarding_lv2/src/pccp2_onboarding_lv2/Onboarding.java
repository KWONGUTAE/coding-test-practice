package pccp2_onboarding_lv2;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

public class Onboarding {
	private long solution(int[] ability, int number) {
		PriorityQueue<Integer> queue = Arrays.stream(ability)
				.boxed()
				.collect(Collectors.toCollection(PriorityQueue::new));
		
		while (number > 0) {
			int min1 = queue.poll();
			int min2 = queue.poll();
			
			queue.add(min1 + min2);
			queue.add(min1 + min2);
			
			number--;
		}
		
		return queue.stream().reduce(0, Integer::sum);
	}

	public static void main(String[] args) {
		Onboarding o = new Onboarding();
		int[] ability = new int[] {10, 3, 7, 2};
		int number = 2;
		long result = o.solution(ability, number);
		
		System.out.println(result);
	}

}
