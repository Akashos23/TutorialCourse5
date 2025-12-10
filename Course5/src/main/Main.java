package main;

import java.util.ArrayList;
import java.util.Arrays;

import node.Node;
import node.Tree;

public class Main {

	public static void main(String[] args) {
		Tree tree = new Tree();
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(5, 3, 7, 1, 4, 6, 8));
		Node nodeTree = tree.CreateTree(list, null);
		
		System.out.println("Valeur existante dans l'arbre : " + tree.ExistValueInTree(nodeTree, 5));
		System.out.println("Valeur existante dans l'arbre : " + tree.ExistValueInTree(nodeTree, 8));
		System.out.println("Valeur existante dans l'arbre : " + tree.ExistValueInTree(nodeTree, 12));
		System.out.println("Valeur existante dans l'arbre : " + tree.ExistValueInTree(nodeTree, 44));
		
		nodeTree = tree.AddElement(nodeTree, nodeTree, 12);
		
		System.out.println("Valeur existante dans l'arbre : " + tree.ExistValueInTree(nodeTree, 12));
		
		System.out.println("In Order");
		tree.InOrderTreeWalk(nodeTree);
		System.out.println();
		System.out.println("Post Order");
		tree.PostOrderTreeWalk(nodeTree);
		System.out.println();
		System.out.println("Pre Order");
		tree.PreOrderTreeWalk(nodeTree);
	}

}
