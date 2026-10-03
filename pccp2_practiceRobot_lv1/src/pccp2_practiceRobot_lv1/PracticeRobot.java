package pccp2_practiceRobot_lv1;

public class PracticeRobot {
	
	private static final int[][] dir = new int[][] {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
	private static final char RIGHT = 'R';
	private static final char LEFT = 'L';
	private static final char GO = 'G';
	private static final char BACK = 'B';
	private static final int X = 0;
	private static final int Y = 1;

	
	private int getDir(int curr, char next) {
		if (next == RIGHT) return (curr + 1) % dir.length;
		return (curr + 3) % dir.length;
	}
	
	private int[] solution(String command) {
		int curr = 0;
		int[] position = new int[] {0, 0};
		
		for (char c : command.toCharArray()) {
			switch (c) {
				case RIGHT, LEFT -> {
					curr = getDir(curr, c);
				}
				case GO -> {
					position[X] += dir[curr][X];
					position[Y] += dir[curr][Y];
				}
				case BACK -> {
					int backCase = (curr + 2) % 4;
					position[X] += dir[backCase][X];
					position[Y] += dir[backCase][Y];
				}
			}
		}
		
		return position;
	}

	public static void main(String[] args) {	
		PracticeRobot pr = new PracticeRobot();
		String command = "GRGRGRB";
		int[] result = pr.solution(command);
		
		System.out.printf("[%d, %d]", result[X], result[Y]);
	}

}
