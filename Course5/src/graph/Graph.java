package graph;

import java.util.ArrayList;
import java.util.HashMap;

public class Graph {
	private ArrayList<Vertrex> listVertrex;
	
	public Graph() {
		this.listVertrex = new ArrayList<Vertrex>();
	}
	
	public void createGraph(ArrayList<Integer[]> listeArray) {
		for(Integer[] entry : listeArray) {
			Vertrex iteration = new Vertrex(entry[0]);
			Vertrex destination = new Vertrex(entry[1]);
			
			Vertrex existIteration = VertrexExist(entry[0]);
			Vertrex existDestination = VertrexExist(entry[1]);
			
			if(existDestination == null) {
				listVertrex.add(destination);
				
				if(existIteration != null) {
					existIteration.addElementInListVertrex(destination);
				}
				
				if(existIteration == null) {
					listVertrex.add(iteration);
					iteration.addElementInListVertrex(destination);
				}
			}
			
			if(existIteration == null && existDestination != null) {
				listVertrex.add(iteration);
				iteration.addElementInListVertrex(existDestination);
			}
			
			if(existIteration != null && existDestination != null) {
				existIteration.addElementInListVertrex(existDestination);
			}
			
		}
	}
	
	public Vertrex VertrexExist(int val) {
		for(int i = 0; i < listVertrex.size(); i++) {
			if(listVertrex.get(i).getValue() == val) {
				return listVertrex.get(i);
			}
		}
		return null;
	}

	public ArrayList<Vertrex> getListVertrex() {
		return listVertrex;
	}

	public void setListVertrex(ArrayList<Vertrex> listVertrex) {
		this.listVertrex = listVertrex;
	}
	
	
	
	
}
