package ch7_ascMyWay_lv1;

import java.util.Arrays;

public class AscMyWay {
	private String[] asc(String[] arr, int k) {
		return Arrays.stream(arr)
				.sorted((v1, v2) -> Character.compare(v1.charAt(k), v2.charAt(k)))
				.toArray(String[]::new);
	}
	

	public static void main(String[] args) {
		String[] arr = new String[] {"abce", "abcd", "cdx"};
		int k = 2;
		AscMyWay a = new AscMyWay();
		
		arr = a.asc(arr, k);
		
		for (int i = 0; i < arr.length; i++) {
			System.out.printf("%s ", arr[i]);
		}
	}

}
