package ch9_deletionDuplicatedCharacter_lv0;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class DuplicatedCharDeleter {
	private String delete(String input) {
		Set<Character> set = new HashSet<>();
		
		StringBuilder sb = new StringBuilder();
		
		for (char c : input.toCharArray()) {
			if (!set.contains(c)) {
				set.add(c);
				sb.append(String.valueOf(c));
			}
			
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		DuplicatedCharDeleter d = new DuplicatedCharDeleter();
		String result = d.delete("We are the world");
		System.out.println(result);
	}

}
