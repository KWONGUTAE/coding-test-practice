package ch11_stockPrice_lv2;

import java.util.Stack;

public class StockPricer {
	private static final int KEY = 0;
	private static final int VALUE = 1;

	private int[] solution(int[] prices) {
		
		int[] sol = new int[prices.length];
		Stack<int[]> stack = new Stack<>();
		for (int i = 0; i < prices.length; i++) {
			if (stack.isEmpty()) stack.push(new int[] {i, prices[i]});
			else {
				if (stack.peek()[VALUE] > prices[i]) {
					while(!stack.isEmpty() && stack.peek()[VALUE] > prices[i]) {
						int[] temp = stack.pop();
						sol[temp[KEY]] = i - temp[KEY]; 
					}
					stack.push(new int[] {i, prices[i]});
				} else {
					stack.push(new int[] {i, prices[i]});
				}
			}
		}
		
		int count = 0;
		while(!stack.isEmpty()) {
			int[] curr = stack.peek();
			
			sol[curr[KEY]] = count;
			stack.pop();	

			if (!stack.isEmpty() ) {
				int[] next = stack.peek();
				count += curr[KEY] - next[KEY];
			}
		}
		
		return sol;
	}

	public static void main(String[] args) {
		StockPricer sp = new StockPricer();
		int[] prices = new int[] {23, 24, 25, 21, 20, 22, 26, 23};
		int[] result = sp.solution(prices);
		
		for (int i : result) {
			System.out.println(i);
		}

	}

}
