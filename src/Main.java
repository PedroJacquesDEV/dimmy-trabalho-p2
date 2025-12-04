    public static void main(String[] args) {
    MinHeap heap = new MinHeap();


    int[] valores = {4000, 10, 500, 100, 1250, 5, 750};

    System.out.println("Inserindo valores aleatórios...");
    for (int v : valores) {
        heap.inserir(v);
    }

    System.out.println("Heap estruturado (array): " + heap.lista);

    System.out.println("\n--- Removendo Mínimos (Extract-MIN) ---");
    while (!heap.isEmpty()) {
        System.out.println("Retirado: " + heap.extractMin());
    }
}
