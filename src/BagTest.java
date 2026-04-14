/*
 * Program to demonstrate how the Bag class works
 * with additional methods: size, merge, and distinct.
 */
public class BagTest {

    public static void main(String[] args) {
        Bag<String> bag1 = new Bag<>();
        Bag<String> bag2 = new Bag<>();

        // Add elements to bag1
        bag1.add("Apple");
        bag1.add("Banana");
        bag1.add("Apple");
        bag1.add("Orange");

        // Add elements to bag2
        bag2.add("Grape");
        bag2.add("Banana");
        bag2.add("Pear");
        bag2.add("Grape");

        // Print original bags
        System.out.println("Bag 1 Contents: " + bag1);
        System.out.println("Bag 2 Contents: " + bag2);

        // Print sizes
        System.out.println("\nSize of Bag 1: " + bag1.size());
        System.out.println("Size of Bag 2: " + bag2.size());

        // Show count example
        System.out.println("\nCount of 'Apple' in Bag 1: " + bag1.count("Apple"));
        System.out.println("Bag 1 contains 'Orange': " + bag1.contains("Orange"));

        // Remove one item
        boolean removed = bag1.remove("Banana");
        System.out.println("\nRemoved 'Banana' from Bag 1: " + removed);
        System.out.println("Bag 1 after removal: " + bag1);

        // Merge bag2 into bag1
        bag1.merge(bag2);
        System.out.println("\nMerged Bag Contents: " + bag1);

        // Create distinct bag
        Bag<String> distinctBag = bag1.distinct();
        System.out.println("Distinct Bag Contents: " + distinctBag);

        // Check if empty
        System.out.println("\nIs Bag 1 empty? " + bag1.isEmpty());
    }
}