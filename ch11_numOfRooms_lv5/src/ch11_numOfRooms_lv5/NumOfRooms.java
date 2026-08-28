package ch11_numOfRooms_lv5;

import java.util.HashSet;
import java.util.Set;

public class NumOfRooms {
	public static int ROOMS = 0;
	public static boolean FLAG = false;
	
	public enum Direction {
		ZERO(0, 1), 		
		ONE(1, 1),
		TWO(1, 0),
		THREE(1, -1),
		FOUR(0, -1),
		FIVE(-1, -1),
		SIX(-1, 0),
		SEVEN(-1, 1);
		
		private int dx;
		private int dy;
		
		Direction(int dx, int dy) {
			this.dx = dx;
			this.dy = dy;
		}
		
		public int getDx() { return dx; }
		public int getDy() { return dy; }

	}
	
	public class Position {
		int x;
		int y;
		
		public Position(int x, int y) {
			this.x = x;
			this.y = y;
		}
		
		public void move(int nextX, int nextY) {
			this.x += nextX;
			this.y += nextY;
		}
		
		public boolean equals(Object o) {
			if (this == o) return true;
			if (o == null || getClass() != o.getClass()) return false;
			
			Position position = (Position) o;
			return x == position.x && y == position.y;
		}
		
		@Override
	    public int hashCode() {
	        return java.util.Objects.hash(x, y);
	    }
	}
	
	
	
	
	private int solution(int[] arrows) {
		ROOMS = 0;
		FLAG = false;
		
		Set<Position> set = new HashSet<>();

		Position curr = new Position(0, 0);
		set.add(new Position(curr.x, curr.y));
		
		for (int arrow : arrows) {
			curr = moveToDir(curr, set, arrow);
			curr = moveToDir(curr, set, arrow);
		}
		return ROOMS;
	}
	
	private Position moveToDir(Position curr, Set<Position> set, int arrow) {
		Direction dir = Direction.values()[arrow];
		
		Position before = new Position(curr.x, curr.y);
		curr.move(dir.getDx(), dir.getDy());
		checkStatus(before, curr, set);
		set.add(new Position(curr.x, curr.y));
		
		return curr;
	}
	
	private void checkStatus(Position before, Position curr, Set<Position> set) {
		if (before.equals(curr)) FLAG = false;
		
		if (set.contains(curr) && FLAG) {
			ROOMS++;
			FLAG = false;
		}
		
		if (!set.contains(curr) && !before.equals(curr)) {
			FLAG = true;
		} else {
			FLAG = false;
		}
	}

	public static void main(String[] args) {
		NumOfRooms nor = new NumOfRooms();
		int[] arrows = new int[] {6, 6, 6, 4, 4, 4, 2, 2, 2, 0, 0, 0, 1, 6, 5, 5, 3, 6, 0};
		int result = nor.solution(arrows);
		
		System.out.println(result);

	}

}
