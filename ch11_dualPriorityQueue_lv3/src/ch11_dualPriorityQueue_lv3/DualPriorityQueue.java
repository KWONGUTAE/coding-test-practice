package ch11_dualPriorityQueue_lv3;

import java.util.*;

public class DualPriorityQueue {
	private static final String MIN = "D -1";
	private static final String MAX = "D 1";
	private static final String INSERT = "I ";

	
	private long[] solution(String[] operations) {
		PriorityQueue<Long> pqMax = new PriorityQueue<>(Collections.reverseOrder());
		PriorityQueue<Long> pqMin = new PriorityQueue<>();
		Map<Long, Integer> countMap = new HashMap<>();
		
		for(String o : operations) {
			if (o.equals(MIN)) {
                while (!pqMax.isEmpty() && countMap.getOrDefault(pqMin.peek(), 0) == 0) {
                	pqMin.poll();
                }
                if (!pqMin.isEmpty()) {
                    long minVal = pqMin.poll();
                    countMap.put(minVal, countMap.get(minVal) - 1);
                }
			} else if (o.equals(MAX)) {
                while (!pqMax.isEmpty() && countMap.getOrDefault(pqMax.peek(), 0) == 0) {
                    pqMax.poll();
                }
                if (!pqMax.isEmpty()) {
                    long maxVal = pqMax.poll();
                    countMap.put(maxVal, countMap.get(maxVal) - 1);
                }
			} else if(o.substring(0, 2).equals(INSERT)) {
				long num = Long.parseLong(o.substring(2, o.length()));
				pqMax.add(num);
				pqMin.add(num);
                countMap.put(num, countMap.getOrDefault(num, 0) + 1);
			}
		}
		
		while (!pqMax.isEmpty() && countMap.getOrDefault(pqMax.peek(), 0) == 0) {
            pqMax.poll();
        }
		while (!pqMax.isEmpty() && countMap.getOrDefault(pqMin.peek(), 0) == 0) {
        	pqMin.poll();
        }
		
		if (pqMax.isEmpty() || pqMin.isEmpty()) {
			return new long[] {0, 0};
		}
		
		return new long[] {pqMax.peek(), pqMin.peek()};
	}

	public static void main(String[] args) {
		DualPriorityQueue dpq = new DualPriorityQueue();
		String[] operations = new String[] {"I 16", "I -5643", "D -1", "D 1", "D 1", "I 123", "D -1"}; 
		String[] operations2 = new String[] {"I -45", "I 653", "D 1", "I -642", "I 45", "I 97", "D 1", "D -1", "I 333"}; 

		long[] result = dpq.solution(operations2);
		for (long r : result) {
			System.out.printf("%d ", r);
		}
	}

}
