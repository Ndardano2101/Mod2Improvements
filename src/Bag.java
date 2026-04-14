import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/*
 * Bag ADT implementation
 * A bag is a collection that allows duplicate elements
 * and does not maintain any particular order.
 */
public class Bag<T> {

    // Internal list used to store the elements of the bag
    private final List<T> items;

    /*
     * Constructor
     * Creates an empty bag.
     */
    public Bag() {
        items = new ArrayList<>();
    }

    /*
     * Adds an item to the bag.
     */
    public void add(T item) {
        items.add(item);
    }

    /*
     * Removes one occurrence of the specified item.
     * Returns true if the item was removed, otherwise false.
     */
    public boolean remove(T item) {
        return items.remove(item);
    }

    /*
     * Checks if an item exists in the bag.
     */
    public boolean contains(T item) {
        return items.contains(item);
    }

    /*
     * Counts how many times an item appears in the bag.
     */
    public int count(T item) {
        int count = 0;

        for (T element : items) {
            if (Objects.equals(element, item)) {
                count++;
            }
        }

        return count;
    }

    /*
     * Returns the total number of elements in the bag,
     * including duplicates.
     */
    public int size() {
        return items.size();
    }

    /*
     * Returns true if the bag has no elements.
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /*
     * Merges all elements from another bag into the current bag.
     */
    public void merge(Bag<T> otherBag) {
        if (otherBag == null) {
            throw new IllegalArgumentException("Other bag cannot be null.");
        }

        items.addAll(otherBag.items);
    }

    /*
     * Creates and returns a new bag containing only distinct elements.
     */
    public Bag<T> distinct() {
        Bag<T> distinctBag = new Bag<>();

        for (T element : items) {
            if (!distinctBag.contains(element)) {
                distinctBag.add(element);
            }
        }

        return distinctBag;
    }

    /*
     * Prints the contents of the bag.
     */
    public void printBag() {
        System.out.println(this);
    }

    /*
     * Returns a string representation of the bag.
     */
    @Override
    public String toString() {
        return items.toString();
    }
}