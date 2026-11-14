package kbank2026_2_sol1;

import java.util.Arrays;

public class Solution {
	int max = Integer.MIN_VALUE; 
	int n;
	
	
	public int solution(int[][] cards, int n) {
		this.n = n;
		int[] board = new int[n + 1];
		Arrays.fill(board, -1);
		
		search(cards, board, 0);
		
		return max;
	}
	
	private void search(int[][] cards, int[] board, int lv) {
		
		if (lv >= cards.length) {
			setMax(board);
			return;
		};
		
		int[] turn = cards[lv];
		for (int i = 0; i < turn.length; i += 2) {
			if (board[turn[i]] != -1) {
				setMax(board);
				continue;
 			}

			board[turn[i]] = turn[i + 1];
			search(cards, board, lv + 1);
			board[turn[i]] = -1;
		}
		
		return;
	}
	
	private void setMax(int[] board) {
		int total = 0;
		int len = 0;    // 현재 연속 구간의 길이 (카드 종류 무관)
		int mul = 0;    // 현재 구간 안의 곱하기 카드 수
		int minus = 0;  // 판 전체의 빼기 카드 수

		// i == n + 1 은 마지막 구간을 닫기 위한 가상의 빈 칸
		for (int i = 1; i <= n + 1; i++) {
			if (i <= n && board[i] != -1) {
				len++;
				if (board[i] == 1) mul++;
				else if (board[i] == 2) minus++;
			} else {
				long sum = (long) len * (len + 1) / 2;
				for (int k = 0; k < mul; k++) sum *= (len + 1);
				total += sum;
				len = 0;
				mul = 0;
			}
		}

		total -= 10L * minus;
		max = Math.max(max, total);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
