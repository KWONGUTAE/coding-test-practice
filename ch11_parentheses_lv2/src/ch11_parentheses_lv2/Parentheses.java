package ch11_parentheses_lv2;

import java.util.Stack;

public class Parentheses {
	private boolean solution(String str) {
		Stack<Character> stack = new Stack<>();
		for (char c : str.toCharArray()) {
			switch (c) {
				case '(' -> stack.push(c);
				case ')' -> {
					if (stack.isEmpty()) return false;
					stack.pop();
				}
			}
		}
		
		if (!stack.isEmpty()) return false;
		else return true;
	}

	public static void main(String[] args) {
		Parentheses p = new Parentheses();
		String str = "(()(";
		boolean b = p.solution(str);
		System.out.println(b);

	}

}
