package ch8_RankingSearch_lv2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class RankingSearcher {
	private Map<String, List<Integer>> buildScoresMap(String[] info) {
		Map<String, List<Integer>> scoresMap = new HashMap<>();
		
		for (String s : info) {
			String[] tokens = s.split(" ");
			int score = Integer.parseInt(tokens[tokens.length - 1]);
			forEachKey(0, "", tokens, key -> {
				scoresMap.putIfAbsent(key,  new ArrayList<>());
				scoresMap.get(key).add(score);
			});
		}
		
		for (List<Integer> list : scoresMap.values()) {
			Collections.sort(list);
		}
		
		return scoresMap;
	};
	
	private void forEachKey(int index, String prefix, String[] tokens,
			Consumer<String> action) {
		if (index == tokens.length - 1) {
			action.accept(prefix);
			return;
		}
		
		forEachKey(index + 1, prefix + tokens[index], tokens, action);
		forEachKey(index + 1, prefix + "-", tokens, action);
	}
	
	public int[] solution(String[] info, String[] query) {
		Map<String, List<Integer>> scoreMap = buildScoresMap(info);
		
		int[] answer = new int[query.length];
		for (int i = 0; i < answer.length; i++) {
			answer[i] = count(query[i], scoreMap);
		}
		return answer;
	}
	
	public int count(String query, Map<String, List<Integer>> scoreMap) {
		String[] tokens = query.split(" and | ");
		String key = String.join("", Arrays.copyOf(tokens, tokens.length - 1));
		
		List<Integer> list = scoreMap.get(key);
		
		return list.size() - binarySearch(Integer.parseInt(tokens[4]), list);
	}
	
	private int binarySearch(int score, List<Integer> scores) {
		int start = 0;
		int end = scores.size() - 1;
		
		while (start < end) {
			int mid = (start + end) / 2;
			
			if (scores.get(mid) >= score) {
				end = mid;
			} else {
				start = mid + 1;
			}
		}
		
		if (scores.get(start) < score) {
			return scores.size();
		}
		
		return start;
	}
	
	public static void main(String[] args) {
		String[] info = new String[] {
				"java backend junior pizza 150",
				"python frontend senior chicken 210",
				"python frontend senior chicken 150",
				"cpp backend senior pizza 260",
				"java backend junior chicken 80",
				"python backend senior chicken 50",
		};
		String[] query = new String[] {
				"java and backend and junior and pizza 100",
				"python and frontend and senior and chicken 200",
				"cpp and - and senior and pizza 250",
				"- and backend and senior and - 150",
				"- and - and - and chicken 100",
				"- and - and - and - 150",
		};
		
		RankingSearcher rs = new RankingSearcher();
		int[] result = rs.solution(info, query);

		for (int r : result) {
			System.out.printf("%d ", r);
		}
		// 50 80 150 150 210 260
	}

}
