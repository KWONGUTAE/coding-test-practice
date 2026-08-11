package ch9_unFinishedPlayer_lv1;

import java.util.*;

public class UnFinishedPlayer {
	
	private String solution(String[] participants, String[] completions) {
		Map<String, Integer> map = new HashMap<>();
		
		for (String completion : completions) {
			map.putIfAbsent(completion, 0);
			map.put(completion, map.get(completion) + 1);
		}
		
		for (String participant : participants) {
			if (!map.containsKey(map)) return participant;
			else if (map.get(participant) - 1 <= 0) {
				map.remove(participant);
			} else {
				map.remove(participant, map.get(participant) - 1);
			}
		}
		
		return "";
	}

	public static void main(String[] args) {
		UnFinishedPlayer player = new UnFinishedPlayer();
		String[] participant = new String[] {"marina", "josipa", "marina", "vinko", "filipa"};
		String[] completion = new String[] {"josipa", "filipa", "marina", "vinko"};

		String result = player.solution(participant, completion);
		System.out.println(result);
	}

}
