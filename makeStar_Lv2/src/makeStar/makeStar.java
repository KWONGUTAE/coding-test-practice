package makeStar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class makeStar {
	
	private static int[][] line = {{2, -1, 4}, {-2, -1, 4}, {0, -1, 1}, {5, -8, -12}, {5, 8, 12}};
	
	private static class Point {
		long x, y;
		
		private Point(long x, long y) {
			this.x = x;
			this.y = y;
		}
	}
	
	private static Point getIntersaction(long a1, long b1, long c1, long a2, long b2, long c2) {
		double x = (double) (b1 * c2 - b2 * c1) / (a1 * b2 - a2 * b1);
		double y = (double) (c1 * a2 - a1 * c2) / (a1 * b2 - a2 * b1);
		
		if (x % 1 != 0 || y % 1 != 0) return null;
		
		return new Point((long)x, (long)y);
	}
	
	private static Point getMinimum(List<Point> points) {
		long x = Long.MAX_VALUE;
		long y = Long.MAX_VALUE;
		
		for (Point p: points) {
			if (p.x < x) x = p.x;
			if (p.y < y) y = p.y;
		}
		
		return new Point(x, y);
	}
	
	private static Point getMaximum(List<Point> points) {
		long x = Long.MIN_VALUE;
		long y = Long.MIN_VALUE;
		
		for (Point p: points) {
			if (p.x > x) x = p.x;
			if (p.y > y) y = p.y;
		}
		return new Point(x, y);
	}
	
	private static String[] insertStar(Point max, Point min, List<Point> points, char[][] matrix) {
		for (Point p: points) {
			int x = (int) (p.x - min.x);
			int y = (int) (max.y - p.y);
			matrix[y][x] = '*';
		}
		
		String[] result = new String[matrix.length];
		for (int i = 0; i < result.length; i++) {
			result[i] = new String(matrix[i]);
		}
		
		return result;
	}
	
	public static void main(String[] args) {
		List<Point> instersaction = new ArrayList<Point>();
		for (int i = 0; i < line.length; i++) {
			for (int j = i + 1; j < line.length; j++) {
				Point newIntersaction = getIntersaction(line[i][0], line[i][1], line[i][2], 
														line[j][0], line[j][1], line[j][2]);
				
				if (newIntersaction != null) instersaction.add(newIntersaction);
			}
		}
		Point minimum = getMinimum(instersaction);
		Point maximum = getMaximum(instersaction);

		int height = (int) (maximum.y - minimum.y + 1);
		int width = (int) (maximum.x - minimum.x + 1);
		char[][] matrix = new char[height][width];
		for (char [] row: matrix) {
			Arrays.fill(row, '.');
		}
		
		
		String[] result = insertStar(maximum, minimum, instersaction, matrix);
		
		for(String s: result) {
			System.out.println(s);
		}
	}

}


