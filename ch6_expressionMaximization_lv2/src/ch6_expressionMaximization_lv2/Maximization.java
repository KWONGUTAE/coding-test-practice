package ch6_expressionMaximization_lv2;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Maximization {
	private static final String[][] precedences = {
			"+-*".split(""),
			"+*-".split(""),
			"-+*".split(""),
			"-*+".split(""),
			"*+-".split(""),
			"*-+".split(""),
	};
	
	private long calculate(long lhs, long rhs, String op) {
		return switch (op) {
			case "+" -> lhs + rhs;
			case "-" -> lhs - rhs;
			case "*" -> lhs * rhs;
			default -> 0;
		};
	}
	
	private long calculate(List<String> tokens, String[] precedence) {
		for (String op : precedence) {
			for (int i = 0; i < tokens.size(); i++) {
				if (tokens.get(i).equals(op)) {
					long newValue = calculate(Long.parseLong(tokens.get(i - 1)), Long.parseLong(tokens.get(i + 1)), op);
					tokens.set(i - 1, Long.toString(newValue));
					tokens.remove(i + 1);
					tokens.remove(i);
					i--;
				}
			}
		}
		
		return Math.abs(Long.parseLong(tokens.getFirst()));
	}
	
	public static void main(String[] args) {
		String expression = "100-200*300-500+20";
		StringTokenizer tokenizer = new StringTokenizer(expression, "+-*", true);
		List<String> tokens = new ArrayList<>();
		while (tokenizer.hasMoreTokens()) {
			tokens.add(tokenizer.nextToken());
		}
		
		Maximization m = new Maximization();
		long max = 0;
		for (String[] p: precedences) {
			List<String> cp = new ArrayList<>(tokens);
			long value = m.calculate(cp, p);
			if (value > max) {
				max = value;
			}
		}
		
		System.out.println(max);
	}

}
