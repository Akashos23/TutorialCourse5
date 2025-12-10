package node;

import java.util.ArrayList;

public class Tree {
	public Tree() {
		
	}
	
	public Node CreateTree(ArrayList<Integer> listNodes, Node node) {
		if(node == null) {
			node = new Node(listNodes.get(0), null, null);
			listNodes.remove(0);
		}
		
		while(listNodes.size() > 0) {
			AddElement(node, node, listNodes.get(0));
			listNodes.remove(0);
		}
		
		return node;
	}
	
	public boolean ExistValueInTree(Node node, Integer val) {
		if(node.getValue() == val) {
			return true;
		}
		
		if(val < node.getValue()) {
			if(node.getLeft() == null) {
				return false;
			}
			else {
				return ExistValueInTree(node.getLeft(), val);
			}
		}
		else {
			if(node.getRight() == null) {
				return false;
			}
			else {
				return ExistValueInTree(node.getRight(), val);
			}
		}
	}
	
	public void InOrderTreeWalk(Node node) {		
		 if (node == null) {
	            return;
		 }

		 InOrderTreeWalk(node.getLeft());

	     System.out.print(node.getValue() + " ");

	     InOrderTreeWalk(node.getRight());
	}
	
	public void PreOrderTreeWalk(Node node) {		
		 if (node == null) {
	            return;
		 }
		 
		 System.out.print(node.getValue() + " ");

		 PreOrderTreeWalk(node.getLeft());

		 PreOrderTreeWalk(node.getRight());
	}

	
	public void PostOrderTreeWalk(Node node) {		
		 if (node == null) {
	            return;
		 }
		 
		 PostOrderTreeWalk(node.getLeft());

	     PostOrderTreeWalk(node.getRight());
	     
	     System.out.print(node.getValue() + " ");
	}
	
	public Node AddElement(Node NodeParent, Node nodeChild, Integer val) {
		if(val < nodeChild.getValue()) {
			if(nodeChild.getLeft() == null) {
				nodeChild.setLeft(new Node(val, null, null));
				return NodeParent;
			}
			else {
				return AddElement(NodeParent, nodeChild.getLeft(), val);
			}
		}
		else {
			if(nodeChild.getRight() == null) {
				nodeChild.setRight(new Node(val, null, null));
				return NodeParent;
			}
			else {
				return AddElement(NodeParent, nodeChild.getRight(), val);
			}
		}
	}
	
	
}
