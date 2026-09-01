package ch11_diskController_lv3;

import java.util.*;

public class DiskController {
	
	private static class Job {
		public final int start;
		public final int duration;
		
		public Job(int start, int duration) {
			this.start = start;
			this.duration = duration;
		}
	}
	
	public int solution2(int[][] rawJobs) {
		Job[] jobs = new Job[rawJobs.length];
		
		for (int i = 0; i < jobs.length; i++) {
			jobs[i] = new Job(rawJobs[i][0], rawJobs[i][1]);
		}
		
		Arrays.sort(jobs, (a, b) -> Integer.compare(a.start, b.start));
		
		Queue<Job> q = new LinkedList<>(Arrays.asList(jobs));
		
		PriorityQueue<Job> pq = new PriorityQueue<>(
				(a, b) -> Integer.compare(a.duration, b.duration));
		
		int exec = 0;
		int time = 0;
		
		while (!q.isEmpty() || !pq.isEmpty()) {
			while (!q.isEmpty() && q.peek().start <= time) {
				pq.add(q.poll());
			}
			
			if (pq.isEmpty()) {
				time = q.peek().start;
				continue;
			}
			
			Job job = pq.poll();
			exec += time + job.duration - job.start;
			time += job.duration;
		}
		
		return exec / jobs.length;
	}
	
	public int solution(int[][] jobs) {
		Arrays.sort(jobs, (a, b) -> Integer.compare(a[0], b[0]));
		int scheduleClearTime = 0;
		int stackTime = 0;
		int jobsLength = jobs.length;
		
		PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> a[1] - b[1]);
		
		int i = 0;
		scheduleClearTime += jobs[i][1] - jobs[i][0];
		stackTime += scheduleClearTime;
		i++;
		
		while(i < jobsLength || !queue.isEmpty()) {
			while(i < jobsLength && jobs[i][0] <= scheduleClearTime) {
				queue.add(jobs[i++]);
			}
			
			if (!queue.isEmpty()) {
				int[] job = queue.poll();
				stackTime += scheduleClearTime + job[1] - job[0];
				scheduleClearTime += job[1];
			} else {
				scheduleClearTime += 1;
			}
		}
		
		return stackTime / jobsLength;
	}

	public static void main(String[] args) {
		DiskController dc = new DiskController();
		int[][] jobs = new int[][] {{0,3},{1,9},{2,6},{3,2},{10,4},{10,4},{30,1}};
		System.out.println(dc.solution(jobs));
		System.out.println(dc.solution2(jobs));
	}

}
