package ch7_MaxNum_lv2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MaxNum {
	
	private String getMax(int[] numbers) {
		return Arrays.stream(numbers)
				.mapToObj(String::valueOf)
				.sorted((s1, s2) -> {
					int original = Integer.parseInt(s1 + s2);
					int reversed = Integer.parseInt(s2 + s1);
					return reversed - original;
				})
				.collect(Collectors.joining(""))
				.replaceAll("^0+", "0");
	}

	public static void main(String[] args) {
		MaxNum mn = new MaxNum();
		int[] input = new int[] {3, 30, 34, 5, 9};
		String result = mn.getMax(input);
		System.out.println(result);
	}

}
