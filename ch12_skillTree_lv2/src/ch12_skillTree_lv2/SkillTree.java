package ch12_skillTree_lv2;

import java.util.*;

public class SkillTree {
	
	private int solution(String skill, String[] skillTree) {
		int result = 0;
		Set<Character> set = new HashSet<>();
		for (char c : skill.toCharArray()) {
			set.add(c);
		}
		
		for (String st : skillTree) {
			StringBuilder sb = new StringBuilder();
			for (char c : st.toCharArray()) {
				if (set.contains(c)) sb.append(c);
			}
			
			if (st.contains(sb)) result++;
		}
		
		return result;
	}
	
	private int solution2(String skill, String[] skillTree) {
		return (int) Arrays.stream(skillTree)
				.map(s -> s.replaceAll("[^" + skill + "]", ""))
				.filter(skill::startsWith)
				.count();
	}

	public static void main(String[] args) {
		SkillTree st = new SkillTree();
		String skill = "CBD";
		String[] skillTree = new String[] {"BACDE", "CBADF", "AECB", "BDA"};
		int result = st.solution(skill, skillTree);
		System.out.println(result);
	}

}
