package ch13_reportStatus_lv1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ReportStatus {
	private int[] solution(String[] idList, String[] report, int k) {
		Map<String, Set<String>> map = new HashMap<>();
		Set<String> set = new HashSet<>();
		Map<String, Integer> idMap = new HashMap<>();
		int[] result = new int[idList.length];
		
		for (int i = 0; i < idList.length; i++) {
			idMap.put(idList[i], i);
		}
		
		
		for (String r : report) {
			String[] reportion = r.split(" ");
			String reporter = reportion[0];
			String reported = reportion[1];
			
			map.computeIfAbsent(reported, key -> new HashSet<String>()).add(reporter);		
		}
		
		for (String id: idList) {
			if (map.containsKey(id)) {
				Set<String> reporters = map.get(id);
				if (reporters.size() >= k) {
					for (String reporter : reporters) {
						result[idMap.get(reporter)]++;
					}
				}
			}
		}

		return result;
	}

	public static void main(String[] args) {
		ReportStatus rs = new ReportStatus();
		String[] idList = new String[] {"con", "ryan"};
		String[] report = new String[] {"ryan con", "ryan con", "ryan con", "ryan con"};
		int k = 3;
		
		int[] result = rs.solution(idList, report, k);
		for (int r : result) {
			System.out.printf("%d ", r);
		}

	}

}
