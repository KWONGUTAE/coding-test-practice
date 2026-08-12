package ch10_Fibonacci_lv2;

import java.util.Arrays;

public class Fibonacci {
	private long fiboFor(long[] arr, int n) {
		arr[0] = 0;
		arr[1] = 1;

		for (int i = 0; i < n - 1; i++) {
			arr[i + 1] += arr[i];
			if (i + 2 < arr.length) arr[i + 2] += arr[i];
		}
		
		arr[n - 1] += arr[n - 2];
		
		return arr[n - 1] % 1234567;
		
	}
	
	private final int[] mem = new int[100001];
	private int fiboRecursive(int n) {
		if (mem[n] != -1) return mem[n];
		if (n == 0 || n == 1) return n; 
		
		return mem[n] = (fiboRecursive(n - 1) + fiboRecursive(n - 2)) % 1234567;
	}
	
	private void solution1(int n) {
		long result = fiboFor(new long[n], n);
		System.out.println(result);
	}
	
	private void solution2(int n) {
		Arrays.fill(mem, -1);
		for (int i = 0; i < n - 1; i++) {
			fiboRecursive(n);
		}
		System.out.println(fiboRecursive(n));
	}

	public static void main(String[] args) {
		int n = 5;
		
		Fibonacci f = new Fibonacci();

		f.solution1(n);
		f.solution2(n);
	}

}
