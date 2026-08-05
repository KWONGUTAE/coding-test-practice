package ch7_HIndex_lv2;

import java.util.Arrays;

public class HIndex {
	private int binarySearch(int[] input) {
		int n = input.length;
		int low = 0, high = n - 1, h = 0;
		while(low <= high) {
			int mid = (high + low) / 2;
			if (input[mid] >= n - mid) {
				h = n - mid;
				high = mid - 1;
			} else {
				low = mid + 1;
			}
		}
		return h;
	}
	
	
	public static void main(String[] args) {
		int[] input = new int[] {0,2,3,5,9,11};
		Arrays.sort(input);
		
		HIndex h = new HIndex();
		
		System.out.println(h.binarySearch(input));
	}

}
