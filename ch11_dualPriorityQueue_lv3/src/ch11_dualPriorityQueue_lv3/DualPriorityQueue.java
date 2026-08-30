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
	
	public static class Solution {
		private int size = 0;
		private final PriorityQueue<Integer> pqMax = new PriorityQueue<>(Collections.reverseOrder());
		private final PriorityQueue<Integer> pqMin = new PriorityQueue<>();
		
		private void add(int value) {
			pqMax.add(value);
			pqMin.add(value);
			size++;
		}

		private void removeMax() {
			if (size == 0) return;
			pqMax.poll();
			
			if (--size == 0) {
				pqMax.clear();
				pqMin.clear();
			}
		}
		
		private void removeMin() {
			if (size == 0) return;
			pqMin.poll();
			
			if (--size == 0) {
				pqMax.clear();
				pqMin.clear();
			}
		}
		
		private int getMax() {
			if (pqMax.isEmpty()) return 0;
			return pqMax.peek();
		}
		
		private int getMin() {
			if (pqMin.isEmpty()) return 0;
			return pqMin.peek();
		}
		
		private int[] solution(Solution s, String[] operations) {
			for (String operation : operations) {
				String[] tokens = operation.split(" ");
				String commander = tokens[0];
				String number = tokens[1];
				switch (commander) {
					case "I":
						s.add(Integer.parseInt(number));
						break;
					case "D":
						if (number.equals("1")) {
							s.removeMax();
						} else if (number.equals("-1")) {
							s.removeMin();
						}
						break;
				}
			}
			
			return new int[] {getMax(), getMin()};
		}
	}

	public static void main(String[] args) {
		DualPriorityQueue dpq = new DualPriorityQueue();
		String[] operations = new String[] {"I 16", "I -5643", "D -1", "D 1", "D 1", "I 123", "D -1"}; 
		String[] operations2 = new String[] {"I -45", "I 653", "D 1", "I -642", "I 45", "I 97", "D 1", "D -1", "I 333"}; 
		
		Solution s = new Solution();
		int[] result1 = s.solution(s, operations2);
		long[] result2 = dpq.solution(operations2);
		for (long r : result1) {
			System.out.printf("%d ", r);
		}
		for (long r : result2) {
			System.out.printf("%d ", r);
		}
	}

}
