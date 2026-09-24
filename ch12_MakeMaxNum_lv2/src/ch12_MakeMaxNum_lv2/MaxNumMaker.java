package ch12_MakeMaxNum_lv2;

import java.util.Stack;
import java.util.stream.Collectors;

public class MaxNumMaker {
	private String solution(String number, int k) {
		Stack<Character> stack = new Stack<>();
		for (char c : number.toCharArray()) {
			while (k > 0 && !stack.isEmpty() && c > stack.peek()) {
				stack.pop();
				k--;
			}
			stack.push(c);
		}
		
		while(k-- > 0) {
			stack.pop();
		}
		
		return stack.stream()
				.map(String::valueOf)
				.collect(Collectors.joining());
	}

	public static void main(String[] args) {
		MaxNumMaker mnm = new MaxNumMaker();
		String number = "4177252841";
		int k = 4;
		String result = mnm.solution(number, k);
		System.out.println(result);
	}

}
