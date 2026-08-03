package ch6_mockExam_lv2;

import java.util.ArrayList;
import java.util.List;

public class MockExam {
	private class Person {
		int[] answerSheet;
		int correctAnswer;
		
		private Person(int[] answerSheet) {
			this.answerSheet = answerSheet;
		}
	}
	private List<Integer> mockExam(int[] answer) {
		Person p1 = new Person(new int[] {1,2,3,4,5});
		Person p2 = new Person(new int[] {2,1,2,3,2,4,2,5});
		Person p3 = new Person(new int[] {3,3,1,1,2,2,4,4,5,5});

		for (int i = 0; i < answer.length; i++) {
			if (answer[i] == p1.answerSheet[i % p1.answerSheet.length]) {
				p1.correctAnswer++;
			}
			if (answer[i] == p2.answerSheet[i % p2.answerSheet.length]) {
				p2.correctAnswer++;
			}
			if (answer[i] == p3.answerSheet[i % p3.answerSheet.length]) {
				p3.correctAnswer++;
			}
		}

		int max = Math.max(p1.correctAnswer, Math.max(p2.correctAnswer, p3.correctAnswer));
		
		List<Integer> result = new ArrayList<>();
		if (max == p1.correctAnswer) result.add(1);
		if (max == p2.correctAnswer) result.add(2);
		if (max == p3.correctAnswer) result.add(3);

		return result;
	}

	public static void main(String[] args) {
		MockExam me = new MockExam();
		List<Integer> result = me.mockExam(new int[] {1,3,2,4,2});
		for (int r : result) {
			System.out.printf("%d ", r);
		}
	}

}
