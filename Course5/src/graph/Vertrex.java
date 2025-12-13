package graph;

import java.util.ArrayList;
import java.util.HashMap;

public class Vertrex {
	private int value;
	private ArrayList<Vertrex> listVertrex;
	
	public Vertrex(int value) {
		this.value = value;
		this.listVertrex = new ArrayList<>();
	}

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}

	public ArrayList<Vertrex> getListVertrex() {
		return listVertrex;
	}

	public void setListVertrex(ArrayList<Vertrex> listVertrex) {
		this.listVertrex = listVertrex;
	}
	
	public void addElementInListVertrex(Vertrex vertex) {
		this.listVertrex.add(vertex);
	}
	
	
}
