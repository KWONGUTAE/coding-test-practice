package keepDistance_Lv2;

import java.util.Arrays;

public class keepDistance {
	static final int dx[] = {0, -1, 1, 0};
	static final int dy[] = {-1, 0, 0, 1};

	private static boolean isDistanced(char[][] room) {
		for (int y = 0; y < room.length; y++) {
			for (int x = 0; x < room[y].length; x++) {
				if (room[y][x] != 'P') continue;
				if (!isDistanced(room, x, y)) return false;
			}
		}
		return true;
	}
	
	private static boolean isDistanced(char[][] room, int x, int y) {
		for (int d = 0; d < 4; d++) {
			int nx = x + dx[d];
			int ny = y + dy[d];
			if (ny < 0 || ny >= room.length || nx < 0 || nx >= room[ny].length) continue;
			// room[ny][nx]를 통해 다른 응시자에게 도달할 수 있는지 검사
			
			switch(room[ny][nx]) {
				case 'P': return false;
				case 'O': if (isNextToVolunteer(room, nx, ny, 3 - d)) return false; break;
				case 'X': break;
			}
		}
		return true;
	}
	
	private static boolean isNextToVolunteer(char[][] room, int x, int y, int exclude) {
		for (int d = 0; d < 4; d++) {
			if (exclude == d) continue;
			
			int nx = x + dx[d];
			int ny = y + dy[d];
			if (ny < 0 || ny >= room.length || nx < 0 || nx >= room[ny].length) continue;
			if (room[ny][nx] == 'P') return true;
		}
		return false;
	}

	public static void main(String[] args) {
		String[][] places = {{"POOOP", "OXXOX", "OPXPX", "OOXOX", "POXXP"},
							{"POOPX", "OXPXP", "PXXXO", "OXXXO", "OOOPP"},
							{"PXOPX", "OXOXP", "OXPOX", "OXXOP", "PXPOX"},
							{"OOOXX", "XOOOX", "OOOXX", "OXOOX", "OOOOO"},
							{"PXPXP", "XPXPX", "PXPXP", "XPXPX", "PXPXP"}};
		
		int[] answer = new int[places.length];
		Arrays.fill(answer, 1);

		for (int i = 0; i < answer.length; i++) {
			String[] place = places[i];
			char[][] room = new char[place.length][];
			for (int j = 0; j < room.length; j++) {
				room[j] = place[j].toCharArray();
			}
			if (!isDistanced(room)) answer[i] = 0;
		}
		
		System.out.print('[');
		for (int i: answer) {
			System.out.printf("%d, ", i);
		}
		System.out.print(']');
	}
}
