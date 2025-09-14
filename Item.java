import java.util.List;
import java.util.ArrayList;
import java.util.Stack;

class Item {
    private int value;

    public Item(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}

class Container {
    private Item item;
    private List<Container> containers;

    public Container(Item item) {
        this.item = item;
        this.containers = null;
    }

    public Container(List<Container> containers) {
        this.item = null;
        this.containers = containers;
    }

    public boolean isItem() {
        return item != null;
    }

    public Item getItem() {
        return item;
    }

    public List<Container> getContainers() {
        return containers;
    }
}

class ValueCalculator {
    /**
     * TO-DO: Convert this method to be recursive.
     \*
     * This method sums the value of all Items within a nested container structure.
     * The current approach uses a Stack for an iterative, depth-first traversal.
     \*
     * @param container The top-level container.
     * @return The sum of all values.
     */
    public int calculateTotalValue(Container container) {
//        int totalValue = 0;
//        Stack<Container> stack = new Stack<>();
//        stack.push(container);
//
//        while (!stack.isEmpty()) {
//            Container current = stack.pop();
//            if (current.isItem()) {
//                totalValue += current.getItem().getValue();
//            } else {
//                for (Container nestedContainer : current.getContainers()) {
//                    stack.push(nestedContainer);
//                }
//            }
//        }
//        return totalValue;
        if (container.isItem()){
            return container.getItem().getValue();
        }
        int sum = 0;
        for (Container nestedContainer : container.getContainers()){
           sum+=calculateTotalValue(nestedContainer);
        }
        return sum;
    }
    public static void main(String[] args) {
        // Create individual items
        Item item1 = new Item(10);
        Item item2 = new Item(20);
        Item item3 = new Item(30);
        Item item4 = new Item(40);

        // Wrap items inside containers
        Container c1 = new Container(item1); // holds value 10
        Container c2 = new Container(item2); // holds value 20
        Container c3 = new Container(item3); // holds value 30
        Container c4 = new Container(item4); // holds value 40

        // Nest some containers
        List<Container> innerGroup = new ArrayList<>();
        innerGroup.add(c1);
        innerGroup.add(c2);

        Container nestedContainer = new Container(innerGroup); // holds [10, 20]

        // Create a top-level container with mixed contents
        List<Container> topLevel = new ArrayList<>();
        topLevel.add(nestedContainer); // contains [10, 20]
        topLevel.add(c3);              // contains 30
        topLevel.add(c4);              // contains 40

        Container root = new Container(topLevel);

        // Use the ValueCalculator
        ValueCalculator calculator = new ValueCalculator();
        int total = calculator.calculateTotalValue(root);

        System.out.println("Total value of all items = " + total);
    }
}