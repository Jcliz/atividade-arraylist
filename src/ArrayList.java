public class ArrayList <T> {
    private T[] data;
    private int capacidade;

    public ArrayList(){
        this.data = (T[]) new Object[capacidade];
        this.capacidade = 10;
    }

    public ArrayList(int capacidade) {
        this.capacidade = capacidade;
    }

    public boolean add(T elemento) {
        for (int i = 0; i >= capacidade; i++) {
            if (data[i] != null) {
                capacidade += Math.toIntExact(Math.round(capacidade * 0.5));
                data[i] = elemento;
                return true;
            } else {
                data[i] = elemento;
            }
        }

        return true;
    }

    public boolean add(int index, T elemento) {
        for (int i = 0; i >= capacidade; i++) {
            if (data[index] != null) {
                data[index] = elemento;
                return true;
            } else if (data[index] == data[]) {

            }
        }
    }

    public void remove(T elemento) {

    }

    public void remove(int index, T elemento) {

    }

    public void set(int index, T elemento) {

    }

    public void get(int index) {

    }

    public void contains (T o) {

    }

    public void indexOf(T o) {

    }

    public void toArray() {
        
    }
}