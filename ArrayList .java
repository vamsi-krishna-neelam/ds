class ArrayList {
    private int[] arr;
    private int size;
    private int capacity;

    public ArrayList(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        size = 0;
    }

    public void add(int value) {
        if (size == capacity) {
            System.out.println("ArrayList is full");
            return;
        }
        arr[size++] = value;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Invalid Index");
            return -1;
        }
        return arr[index];
    }

    public void remove(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Invalid Index");
            return;
        }
        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
    }

    public int size() {
        return size;
    }

    public void printList() {
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
