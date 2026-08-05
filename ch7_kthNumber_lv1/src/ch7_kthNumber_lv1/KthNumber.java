package ch7_kthNumber_lv1;

import java.util.Arrays;

public class KthNumber {
	
	private int[] getResult(int[] arr, int[][] commands) {
		int[] answer = new int[commands.length];
		
		for (int i = 0; i < commands.length; i++) {
			int[] command = commands[i];
			int from = command[0] - 1;
			int to = command[1];
			int k = command[2] - 1;
			
			int[] sub = Arrays.copyOfRange(arr, from, to);
			Arrays.sort(sub);
			answer[i] = sub[k];
		}
		
		return answer;
	}

	public static void main(String[] args) {
		int[] arr = new int[] {1,5,2,6,3,7,4};
		int[][] commands = new int[][] {{2,5,3}, {4,4,1}, {1,7,3}};
		KthNumber k = new KthNumber();
		int[] results = k.getResult(arr, commands);

		for(int r : results) {
			System.out.printf("%d ", r);
		}
	}

}
