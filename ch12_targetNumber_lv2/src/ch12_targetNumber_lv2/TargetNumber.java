package ch12_targetNumber_lv2;

import java.util.Stack;

public class TargetNumber {
	private static final int VALUE = 0;
	private static final int DEPTH = 1;
	
	private int dfs(int[] numbers, int target, int i, int curr) {
		if (i >= numbers.length) {
			if (curr == target) return 1;
			else return 0;
		}
		
		int result = 0;
		
		result += dfs(numbers, target, i + 1, curr + numbers[i]);
		result += dfs(numbers, target, i + 1, curr - numbers[i]);
		
		return result;
	}
	
	private int stackDfs(int[] numbers, int target) {
		Stack<int[]> stack = new Stack<>();
		
		stack.add(new int[] {0 ,0});
		
		int result = 0;
		
		while(!stack.isEmpty()) {
			
			int[] set = stack.pop(); 
			int value = set[VALUE];
			int depth = set[DEPTH];
			
			if (depth == numbers.length) {
				if (value == target) result++;
				continue;
			}
			
			stack.push(new int[] {value - numbers[depth], depth + 1});
			stack.push(new int[] {value + numbers[depth], depth + 1});
		}
		
		return result;
	}
	

	public static void main(String[] args) {
		TargetNumber tn = new TargetNumber();
		int[] numbers = new int[] {1,1,1,1,1};
		int target = 3;
		int result = tn.dfs(numbers, target, 0, 0);
		int result2 = tn.stackDfs(numbers, target);

		System.out.println(result);
		System.out.println(result2);
	}
}
