package ch12_keypadPressing_lv1;

import static java.util.Map.entry;
import java.util.Map;

public class KeypadPressor {
	
	// 숫자가 들어오면, 1, 3, 7은 L 3, 6, 9는 R
	// 현재 왼쪽 엄지와 오른손 엄지를 좌표로 기억
	// 2, 5, 8, 0 들어오면 연산 후 LR 결정
	
	private static final int X = 0;
	private static final int Y = 1;
	private static final String lHand = "left";	
	
	Map<Integer, int[]> keypad = Map.ofEntries(
		    entry(0, new int[]{1, 3}),
		    entry(1, new int[]{0, 0}),
		    entry(2, new int[]{1, 0}),
		    entry(3, new int[]{2, 0}),
		    entry(4, new int[]{0, 1}),
		    entry(5, new int[]{1, 1}),
		    entry(6, new int[]{2, 1}),
		    entry(7, new int[]{0, 2}),
		    entry(8, new int[]{1, 2}),
		    entry(9, new int[]{2, 2})
		);
	
	public class Point {
		int x, y;
		
		public Point(int x, int y) {
			this.x = x;
			this.y = y;
		}
	}
	
	private String solution(int[] numbers, String hand) {
		StringBuilder sb = new StringBuilder();
		Point l = new Point(0, 3);
		Point r = new Point(2, 3);
		
		
		for (int number : numbers) {
			switch (number) {
				case 1, 4, 7 -> {
					sb.append("L");
					int[] point = keypad.get(number);
					l.x = point[X];
					l.y = point[Y];
				}
				case 3, 6, 9 -> {
					sb.append("R");
					int[] point = keypad.get(number);
					r.x = point[X];
					r.y = point[Y];
				}
				case 2, 5, 8, 0 -> {
					if (decideHand(number, hand, l, r)) {
						sb.append("L");
						int[] point = keypad.get(number);
						l.x = point[X];
						l.y = point[Y];
					}
					else {
						sb.append("R");
						int[] point = keypad.get(number);
						r.x = point[X];
						r.y = point[Y];
					}
				}
			}
		}
		
		return sb.toString();
	}
	
	private boolean decideHand(int number, String hand, Point l, Point r) {
		int[] point = keypad.get(number);
				
		int distanceLeft = Math.abs(point[X] - l.x) + Math.abs(point[Y] - l.y);
		int distanceRight = Math.abs(point[X] - r.x) + Math.abs(point[Y] - r.y);
		
		if (distanceLeft < distanceRight) return true;
	    if (distanceLeft > distanceRight) return false;
	    return hand.equals(lHand);

	}

	public static void main(String[] args) {
		KeypadPressor kp = new KeypadPressor();
		int[] numbers = new int[] {1,2,3,4,5,6,7,8,9,0};
		String hand = "right";
		String result = kp.solution(numbers, hand);
		System.out.println(result);
	}

}
