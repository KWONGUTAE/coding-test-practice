package ch11_functionDevelop_lv2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FunctionDeveloper {
	public static final int threshold = 100;
	
	private int[] develop(int[] progresses, int[] speeds) {
		Queue<Integer> pQueue = new LinkedList<>();
		Queue<Integer> sQueue = new LinkedList<>();
		List<Integer> list = new ArrayList<>();
		
		for (int i = 0; i < progresses.length; i++) {
			pQueue.add(progresses[i]);
			sQueue.add(speeds[i]);
		}

		int developed = 0;

		while(!pQueue.isEmpty()) {
			developed = 0;
			
			for (int i = 0; i < pQueue.size(); i++) {
				int p = pQueue.poll();
				int s = sQueue.poll();
				
				pQueue.add(p + s);
				sQueue.add(s);
			}
			
			while(!pQueue.isEmpty()) {
				if(pQueue.peek() >= threshold) {
					pQueue.poll();
					sQueue.poll();
					developed++;
				} else break;
			}

			if (developed > 0) {
				list.add(developed);
			}
		}
		
		return list.stream().mapToInt(i -> i).toArray();

	}
	
	public int[] solution(int[] progresses, int[] speeds) {
		Queue<Integer> q = new LinkedList<>();
		for (int i = 0; i < progresses.length; i++) {
			q.add(i);
		}
		
		List<Integer> result = new ArrayList<>();
		int days = 0;
		int count = 0;
		while(!q.isEmpty()) {
			int index = q.poll();
			int expiration = (int) Math.ceil(
					(double) (100 - progresses[index]) / speeds[index]);
			if (expiration > days) {
				if (days != 0) {
					result.add(count);
					count = 0;
				}
				days = expiration;
			}
			count++;
		}
		
		result.add(count);
		return result.stream().mapToInt(Integer::intValue).toArray();
	}

	public static void main(String[] args) {
		int[] progresses = new int[] { 95, 90, 99, 99, 80, 99 };
		int[] speeds = new int[] { 1, 1, 1, 1, 1, 1 };
		FunctionDeveloper fd = new FunctionDeveloper();
		int[] result = fd.develop(progresses, speeds);
		
		for (int r : result) {
			System.out.printf("%d, ", r);
		}
	}

}
