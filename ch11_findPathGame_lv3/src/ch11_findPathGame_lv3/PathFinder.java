package ch11_findPathGame_lv3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PathFinder {
	
	private static final int X = 0;
	private static final int Y = 1;
	private static final int ORDER = 2;
	
	public class Node {
		int value;
		Node parent;
		Node lChild;
		Node rChild;
	}
	
	public Node findPath(int[][] nodeInfo, int start, int end, Node pNode) {
		if (start > end) return null;
		int maxIndex = 0;
		int max = Integer.MIN_VALUE;
		for (int i = start; i <= end; i++) {
			if (max < nodeInfo[i][Y]) {
				max = nodeInfo[i][Y];
				maxIndex = i;
			}
		}
		
		
		Node node = new Node();
		node.parent = pNode;
		node.value = nodeInfo[maxIndex][ORDER];
		node.lChild = findPath(nodeInfo, start, maxIndex - 1, node);
		node.rChild = findPath(nodeInfo, maxIndex + 1, end, node);
		
		return node;
	}
	
	public void preOrder(Node node, List<Integer> list) {
		
		if (node == null) return;
		
		list.add(node.value);
		preOrder(node.lChild, list);
		preOrder(node.rChild, list);
		
		return;
	}
	
	public void postOrder(Node node, List<Integer> list) {
		
		if (node == null) return;
		
		postOrder(node.lChild, list);
		postOrder(node.rChild, list);
		list.add(node.value);
		
		return;
	}
	
	public int[][] solution(int[][] nodeInfo, PathFinder pf) {
		int[][] editedNodeInfo = new int[nodeInfo.length][3];
		
		for (int i = 0; i < nodeInfo.length; i++) {
			editedNodeInfo[i][X] = nodeInfo[i][X];
			editedNodeInfo[i][Y] = nodeInfo[i][Y];
			editedNodeInfo[i][ORDER] = i + 1;
		}
		
		Arrays.sort(editedNodeInfo, (a, b) -> Integer.compare(a[X], b[X]));
	
		
		Node head = pf.findPath(editedNodeInfo, 0, nodeInfo.length - 1, null);
		
		List<Integer> preList = new ArrayList<>();
		List<Integer> postList = new ArrayList<>();

		pf.preOrder(head, preList);
		pf.postOrder(head, postList);

		preList.stream().mapToInt(i -> i).toArray();
		
		return new int[][] {preList.stream().mapToInt(i -> i).toArray(),
			postList.stream().mapToInt(i -> i).toArray()};
	}

	public static void main(String[] args) {
		int[][] nodeInfo = new int[][] {{5,3}, {11,5}, {13,3}, {3,5}, {6,1}, {1,3}, {8,6}, {7,2}, {2,2}};
		PathFinder pf = new PathFinder();		
		int[][] results = pf.solution(nodeInfo, pf);

		System.out.print("[");
		for (int[] result : results) {
			System.out.print("[");
			for (int r : result) {
				System.out.printf("%d ", r);
			}
			System.out.print("] ");
		}
		System.out.print("]");


	}

}
