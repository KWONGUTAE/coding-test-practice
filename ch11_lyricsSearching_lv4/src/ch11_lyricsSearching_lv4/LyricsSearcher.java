package ch11_lyricsSearching_lv4;

import java.util.*;

public class LyricsSearcher {
	private class Node {
		private final Map<Integer, Integer> terminals = new HashMap<>();
		private final Map<Character, Node> childrens = new HashMap<>();
		
		private void add(String word, int offset) {
			int length = word.length() - offset;
			terminals.put(length, terminals.getOrDefault(length, 0) + 1);
			
			if (length > 0) {
				char c = word.charAt(offset);
				Node child = childrens.getOrDefault(c, new Node());
				child.add(word, offset + 1);
				childrens.put(c, child);
			}
		}
		
		private int count(String query, int offset) {
			if (query.charAt(offset) == '?') {
				return terminals.get(query.length() - offset);
			}
			
			char c = query.charAt(offset);
			if (!childrens.containsKey(c)) return 0;
			return childrens.get(c).count(query, offset + 1);
		}
	}
	
	private int count(String query, Node trie, Node reverseTrie) {
		if (query.startsWith("?")) {
			return reverseTrie.count(new StringBuilder(query).reverse().toString(), 0);
		}
		
		return trie.count(query, 0);
	}
	
	private int[] solution(String[] words, String[] queries) {
		Node trie = new Node();
		Node reverseTrie = new Node();
		
		
		for (String word : words) {
			trie.add(word, 0);
			reverseTrie.add(new StringBuilder(word).reverse().toString(), 0);
		}
		
		return Arrays.stream(queries)
				.mapToInt(query -> count(query, trie, reverseTrie))
				.toArray();
 	}

	public static void main(String[] args) {
		String[] words = new String[] {"frodo", "front", "frost", "frozen", "frame", "kakao"};
		String[] queries = new String[] {"fro??", "????o", "fr???", "fro???", "pro?"};

		LyricsSearcher ls = new LyricsSearcher();
		int[] answer = ls.solution(words, queries);
		
		for (int a : answer) {
			System.out.printf("%d ", a);
		}
	}

}
