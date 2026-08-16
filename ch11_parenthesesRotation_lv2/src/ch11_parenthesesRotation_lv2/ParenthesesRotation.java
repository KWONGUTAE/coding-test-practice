package ch11_parenthesesRotation_lv2;

import java.util.Stack;

public class ParenthesesRotation {
	
	private int solution(String str) {
		int result = 0;
		boolean flag = true;
		
		Stack<Character> stack = new Stack<>();
		
		for (int i = 0; i < str.length(); i++) {
			flag = true;
			for (int j = i; j < str.length() + i; j++) {
				char c = str.charAt(j % str.length());
				
				switch (c) {
					case '(' -> stack.push(')'); 
					case '[' -> stack.push(']'); 				
					case '{' -> stack.push('}'); 
					case ')', ']', '}' -> {
						if (stack.isEmpty() || (stack.pop() != c)) {
							flag = false;
							continue;
						}
					}
				}
			}
			if (flag) result++;
		}
		
		return result;
	}

	public static void main(String[] args) {
		ParenthesesRotation pr = new ParenthesesRotation();
		String str = "[](){}";
		int result = pr.solution(str);
		System.out.println(result);
	}

}
