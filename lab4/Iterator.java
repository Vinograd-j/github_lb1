package lab4;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

interface Iterator<E> {

    boolean hasNext();

    E next();

}

interface Iterable<E> {

    Iterator<E> iterator();

}

class Scene implements Iterable<String>  {

    private final List<String> meshes;

    public Scene(List<String> meshes) {
        this.meshes = meshes;
    }

    @Override
    public Iterator<String> iterator() {
        return new MeshIterator();
    }


    private class MeshIterator implements Iterator<String> {

        private int cursor = 0;

        @Override
        public boolean hasNext() {
            return cursor < meshes.size();
        }

        @Override
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return meshes.get(cursor++);
        }
    }

}

class Main {
    public static void main(String[] args) {
        List<String> meshes = new ArrayList<>();
        meshes.add("Sphere");
        meshes.add("Cube");
        meshes.add("Plane");
        meshes.add("Triangle");

        Scene scene = new Scene(meshes);

        Iterator<String> iterator = scene.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
