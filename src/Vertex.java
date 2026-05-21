import java.util.*;
//verrtex based now
public class Vertex<T> {
    private T data;
    private Map<Vertex<T>, Double> adjacentVertices;

    public Vertex(T data) {
        this.data = data;
        this.adjacentVertices = new LinkedHashMap<>();
    }

    public void add(Vertex<T> v){
        adjacentVertices.put(v, 1.0);
    }

    public T getData() {
        return data;
    }

    public void addWeighted(Vertex<T> v, double weight) {
        adjacentVertices.put(v, weight);
    }

    public double getWeight(Vertex<T> v) {
        return adjacentVertices.getOrDefault(v, Double.MAX_VALUE);
    }

    public int size(){
        return adjacentVertices.size();
    }

    public boolean contains(T item){
        return adjacentVertices.containsKey(new Vertex<>(item));
    }

    public List<T> adjacencyList(){
        List<T> list = new LinkedList<>();

        for (Vertex<T> item : adjacentVertices.keySet()){
            list.add(item.data);
        }

        return list;
    }

    public List<Vertex<T>> adjacencyListVertices() {
        return new LinkedList<>(adjacentVertices.keySet());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vertex<?> vertex)) return false;
        return Objects.equals(data, vertex.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data);
    }
}