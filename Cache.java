import java.util.LinkedList;

public class Cache<T> {
    private final int maxSize;
    private final LinkedList<T> list;

    public Cache(int n) {
        this.maxSize = n;
        this.list = new LinkedList<>();
    }

    public void add(T item) {
        list.addLast(item);
        if (list.size() > maxSize) {
            list.removeFirst();
        }
    }

    public boolean remove(T item) {
        return list.removeFirstOccurrence(item);
    }

    public boolean exists(T item) {
        return list.contains(item);
    }

    public T getFirst() {
        return list.isEmpty() ? null : list.getFirst();
    }

    public T getLast() {
        return list.isEmpty() ? null : list.getLast();
    }

    public T getItemByIndex(int i) {
        return (i >= 0 && i < list.size()) ? list.get(i) : null;
    }

    public static void main(String[] args) {
        Cache<String> cache = new Cache<>(3);

        // Добавление элементов
        cache.add("A");
        cache.add("B");
        cache.add("C");
        cache.add("D"); // A должна быть удалена

        // Проверка существования
        System.out.println("Exists B: " + cache.exists("B")); // true
        System.out.println("Exists A: " + cache.exists("A")); // false

        // Удаление элемента
        System.out.println("Remove B: " + cache.remove("B")); // true
        System.out.println("Exists B: " + cache.exists("B")); // false

        // Получение элементов
        System.out.println("First: " + cache.getFirst()); // C
        System.out.println("Last: " + cache.getLast());  // D

        // Получение по индексу
        System.out.println("Index 0: " + cache.getItemByIndex(0)); // C
        System.out.println("Index 2: " + cache.getItemByIndex(2)); // null
    }
}