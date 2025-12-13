package main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

import graph.Graph;
import graph.GraphFunction;
import graph.Vertrex;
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
		
		//GRAPH
		Graph graph = new Graph();
		
		ArrayList<Integer[]> listTab = new ArrayList<>();
		Integer[] tab1 = {1, 2};
		Integer[] tab2 = {2, 3};
		Integer[] tab3 = {3, 1};
		Integer[] tab4 = {3, 4};
		
		listTab.add(tab1);
		listTab.add(tab2);
		listTab.add(tab3);
		listTab.add(tab4);
		
		graph.createGraph(listTab);
		
		ArrayList<Vertrex> listVertrex = graph.getListVertrex();
		System.out.println();
		for(int i = 0; i < listVertrex.size(); i++) {
			System.out.println(listVertrex.get(i).getValue() + " ");
			System.out.print("liste : " + listVertrex.get(i).getListVertrex().size() + " ");
			System.out.println("");
		}
		
		GraphFunction graphFunction = new GraphFunction();
		ArrayList<Vertrex> listVertrexPath = graphFunction.findPath(graph, listVertrex.get(1), listVertrex.get(3));
		
		for(int i = 0; i < listVertrexPath.size(); i++) {
			System.out.print(listVertrexPath.get(i).getValue() + " ");
		}
		
	}

}
