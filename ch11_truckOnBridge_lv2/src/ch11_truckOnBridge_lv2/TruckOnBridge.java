package ch11_truckOnBridge_lv2;

import java.util.LinkedList;
import java.util.Queue;

public class TruckOnBridge {
	private int solution1(int bridgeLength, int weight, int[] truckWeights) {
		int result = 0;
		
		Queue<Integer> queue = new LinkedList<>();
		for (int w : truckWeights) {
			queue.add(w);
		}
		
		int temp = queue.poll();
		int count = 0;
		while(!queue.isEmpty()){
			int q = queue.poll();
			
			for (int i = 0; i < bridgeLength; i++) {
				count++;
				if (q + temp <= weight) break;
			}
			
			temp = q;

			result += count;
			count = 0;
		};
		
		return result + bridgeLength + 1;
	}
	
	private int solution2(int bridgeLength, int weight, int[] truckWeights) {
		int bridgeWeight = 0;
		Queue<Integer> queue = new LinkedList<>();
		for (int i = 0; i < bridgeLength; i++) {
			queue.add(0);
		}
		
		int time = 0;
		int truckIndex = 0;
		while (truckIndex < truckWeights.length) {
			bridgeWeight -= queue.poll();
			
			int truckWeight = truckWeights[truckIndex++];
			if (bridgeWeight + truckWeight <= weight) {
				queue.add(truckWeight);
				bridgeWeight += truckWeight;
			} else {
				queue.add(0);
			}
			
			time++;
		}
		
		while (bridgeWeight > 0) {
			bridgeWeight -= queue.poll();
			time++;
		}
		
		return time;
	}

	public static void main(String[] args) {
		TruckOnBridge tob = new TruckOnBridge();
		int bridgeLength = 100, weight = 100;
		int[] truckWeights = new int[] {10, 10, 10, 10, 10, 10, 10, 10, 10, 10};
		int result = tob.solution2(bridgeLength, weight, truckWeights);
		System.out.println(result);
	}
}
