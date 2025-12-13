package graph;

import java.util.ArrayList;
import java.util.HashSet;

public class GraphFunction {

	public ArrayList<Vertrex> findPath(Graph graph, Vertrex iteration, Vertrex destination) {
		ArrayList<Vertrex> path = new ArrayList<>();
		HashSet<Vertrex> visited = new HashSet<>();

		if (dfs(iteration, destination, visited, path)) {
			return path;
		}
		return null;
	}

	private boolean dfs(Vertrex current, Vertrex destination, HashSet<Vertrex> visited, ArrayList<Vertrex> path) {

		visited.add(current);
		path.add(current);

		if (current == destination) {
			return true;
		}

		for (Vertrex neighbor : current.getListVertrex()) {
			if (!visited.contains(neighbor)) {
				if (dfs(neighbor, destination, visited, path)) {
					return true;
				}
			}
		}

		path.remove(path.size() - 1);
		return false;
	}
}
