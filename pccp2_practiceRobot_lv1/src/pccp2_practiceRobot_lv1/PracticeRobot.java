package pccp2_practiceRobot_lv1;

public class PracticeRobot {
	
	private static final int[] dirX = new int[] {0, 1, 0, -1};
	private static final int[] dirY = new int[] {1, 0, -1, 0};	
	private static final char RIGHT = 'R';
	private static final char LEFT = 'L';
	private static final char GO = 'G';
	private static final char BACK = 'B';
	private static final int X = 0;
	private static final int Y = 1;
	
	private int[] solution(String command) {
		int curr = 0;
		int x = 0;
		int y = 0;
		
		for (char c : command.toCharArray()) {
			switch (c) {
				case RIGHT -> {
					curr = (curr + 3) % 4;
				}
				case LEFT -> {
					curr = (curr + 1) % 4;
				}
				case GO -> {
					x += dirX[curr];
					y += dirY[curr];
				}
				case BACK -> {
					int backCase = (curr + 2) % 4;
					x += dirX[backCase];
					y += dirX[backCase];
				}
			}
		}
		
		return new int[] {x, y};
	}

	public static void main(String[] args) {	
		PracticeRobot pr = new PracticeRobot();
		String command = "GRGRGRB";
		int[] result = pr.solution(command);
		
		System.out.printf("[%d, %d]", result[X], result[Y]);
	}

}
