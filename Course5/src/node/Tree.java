package node;

import java.util.ArrayList;

public class Tree {
	public Tree() {
		
	}
	
	public Node CreateTree(ArrayList<Integer> listNodes, Node node) {
		
		if(node == null) {
			node = new Node(listNodes.get(0), null, null);
		}
		
		if(node.getLeft() == null) {
			Integer indexLow = findLowestIndexThanTheNode(node.getValue(), listNodes);
			
			if(indexLow != null) {
				node.setLeft(new Node(listNodes.get(indexLow), null, null));
				listNodes.remove((int)indexLow);
			}
		}
		else {
			Node newNodeLeft = node.getLeft();
			
			while(newNodeLeft.getLeft() != null) {
				newNodeLeft = newNodeLeft.getLeft();
			}
			
			Integer indexLow = findLowestIndexThanTheNode(newNodeLeft.getValue(), listNodes);
			if(indexLow != null) {
				newNodeLeft.setLeft(new Node(listNodes.get(indexLow), null, null));
				listNodes.remove((int)indexLow);
			}
		}
		
		if(node.getRight() == null) {
			Integer indexBigger = findBiggerIndexThanTheNode(node.getValue(), listNodes);
			
			if(indexBigger != null) {
				node.setRight(new Node(listNodes.get(indexBigger), null, null));
				listNodes.remove((int)indexBigger);
			}
		}
		else {
			Node newNodeRight = node.getRight();
			
			while(newNodeRight.getRight() != null) {
				newNodeRight = newNodeRight.getRight();
			}
			
			Integer indexBigger = findBiggerIndexThanTheNode(newNodeRight.getValue(), listNodes);
			if(indexBigger != null) {
				newNodeRight.setRight(new Node(listNodes.get(indexBigger), null, null));
				listNodes.remove((int)indexBigger);
			}
		}
		System.out.println(listNodes.size());
		if(listNodes.size() > 0) {
			return CreateTree(listNodes, node);
		}
		else {
			return node;
		}
	}
	
	public Integer findLowestIndexThanTheNode(int val, ArrayList<Integer> listNodes) {
		for(int i = 0; i < listNodes.size(); i++) {
			if(listNodes.get(i) < val) {
				return i;
			}
		}
		return null;
	}
	
    public Integer findBiggerIndexThanTheNode(int val, ArrayList<Integer> listNodes) {
    	for(int i = 0; i < listNodes.size(); i++) {
			if(listNodes.get(i) > val) {
				return i;
			}
		}
		return null;
	}
}
