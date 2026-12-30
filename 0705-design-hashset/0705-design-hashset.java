class MyHashSet {

    ArrayList<Integer> a = new ArrayList<>();

    public MyHashSet() {
    }

    public void add(int key) {
        if (!a.contains(key)) {
            a.add(key);
        }
    }

    public void remove(int key) {
        a.remove(Integer.valueOf(key));
    }

    public boolean contains(int key) {
        return a.contains(key);
    }
}