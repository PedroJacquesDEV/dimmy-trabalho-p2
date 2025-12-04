import java.util.ArrayList;
class MinHeap {

    ArrayList<Integer> lista;

    public MinHeap() {
        this.lista = new ArrayList<>();
    }

    public boolean isEmpty() {
        return lista.isEmpty();
    }

    public int extractMin() {
        if (lista.isEmpty()) {
            throw new RuntimeException("Heap vazio");
        }

        int min = lista.get(0);

        int ultimo = lista.remove(lista.size() - 1);

        if (!lista.isEmpty()) {
            lista.set(0, ultimo);
            descer(0);
        }

        return min;
    }

    private void descer(int i) {
        int tam = lista.size();

        while (true) {
            int esq = 2 * i + 1;
            int dir = 2 * i + 2;
            int menor = i;

            if (esq < tam && lista.get(esq) < lista.get(menor)) {
                menor = esq;
            }

            if (dir < tam && lista.get(dir) < lista.get(menor)) {
                menor = dir;
            }

            if (menor == i) {
                break;
            }

            int aux = lista.get(i);
            lista.set(i, lista.get(menor));
            lista.set(menor, aux);

            i = menor;
        }
    }

    public void inserir(int val) {
        lista.add(val);
        int i = lista.size() - 1;
        while (i > 0) {
            int pai = (i - 1) / 2;
            if (lista.get(i) >= lista.get(pai)) break;

            int aux = lista.get(i);
            lista.set(i, lista.get(pai));
            lista.set(pai, aux);
            i = pai;
        }
    }
}