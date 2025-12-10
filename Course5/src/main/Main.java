package main;

import java.util.ArrayList;
import java.util.Arrays;

import node.Tree;

public class Main {

	public static void main(String[] args) {
		Tree tree = new Tree();
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(5, 3, 7, 1, 4, 6, 8));
		tree.CreateTree(list, null);
		

	}

}
