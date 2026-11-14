package kbank2026_2_sol2;

import java.util.*;

public class Solution {
	public int[] solution(String[] data, int n, int p) {
		Map<String, List<Long>> map = new HashMap<>();
		Set<Integer> userSet = new HashSet<>();
		
		for (String d : data) {
			String[] splited = d.split(" ");
			String dateStr = splited[0];
			String userId = splited[1];
			int year = Integer.parseInt(dateStr.substring(0, 4));
			int month = Integer.parseInt(dateStr.substring(4, 6));
			int day = Integer.parseInt(dateStr.substring(6, 8));
			
			long date = (long) year * 12 * 30 + (long) month * 30 + (long) day;
			
			List<Long> list;
			if (map.containsKey(userId)) {
				list = map.get(userId);
			} else {
				list = new ArrayList<>();
			}
			list.add(date);
			map.put(userId, list);
		}
		
		
		Set<String> keySet = map.keySet();
		
		for (String key : keySet) {
			List<Long> list = map.get(key);
			
			for (int i = 0; i < list.size(); i++) {
				long start = list.get(i);
				int count = 0;
				
				if (list.size() - i < n) break;
				
				for (int j = i; j < n + i; j++) {
					if (list.get(j) - start <= p) {
						count++;
						if (count >= n) {
							userSet.add(Integer.parseInt(key));
						}
					} else {
						count = 0;
						break;
					}
				}
			}
		}
		
		if (userSet.size() == 0) {
			int[] answer = new int[] {-1};
			return answer;
		}
		
		int[] answer = new int[userSet.size()];
		int i = 0;
		for (int user : userSet) {
			answer[i++] = user;
		}
		
		Arrays.sort(answer);
		
		return answer;
	}

}
