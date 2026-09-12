package ch12_wordChanging_lv3;

public class WordChanger {
	
	private static int DEPTH = Integer.MAX_VALUE;
	
	// 바꿀 수 있는 단어
	private boolean changeSuccess(String curr, String next) {
		int diffCount = 0;
		for (int i = 0; i < curr.length(); i++) {
			if (curr.charAt(i) != next.charAt(i)) diffCount++;
			if (diffCount > 1) return false;
		}
		
		return diffCount == 1;	
		
	}
	
	private void search(String curr, String target, String[] words, boolean[] visited) {
		if (curr.equals(target)) {
			int depth = 0;
			for (int i = 0; i < visited.length; i++) {
				if (visited[i]) depth++;
			}
			
			if (DEPTH > depth) DEPTH = depth;
			
			return;
		}
		
 		for (int i = 0; i < words.length; i++) {
			if (!visited[i] && changeSuccess(curr, words[i])) {
				visited[i] = true;
				search(words[i], target, words, visited);
				visited[i] = false;
			}
		}
 		
 		return;
	}
	
	private int solution(String begin, String target, String[] words) {
		boolean[] visited = new boolean[words.length];
		search(begin, target, words, visited);
		
		if (DEPTH == Integer.MAX_VALUE) return 0;
		else return DEPTH;
	}

	public static void main(String[] args) {

		WordChanger wc = new WordChanger();
		String begin = "hit";
		String target = "cog";
		String[] words = new String[] {"hot", "dot", "dog", "lot", "log", "cog"};
		int result = wc.solution(begin, target, words);
		
		System.out.println(result);
	}

}
