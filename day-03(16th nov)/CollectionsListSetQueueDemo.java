import java.util.*;


public class CollectionsListSetQueueDemo {
    public static void main(String[] args) {
        // ArrayList (fast random access) vs LinkedList (fast head/tail insert/delete)
        List<String> arrayList = new ArrayList<>(Arrays.asList("Java", "Spring", "SQL", "Java"));
        List<String> linkedList = new LinkedList<>(arrayList);
        System.out.println("ArrayList: " + arrayList);
        System.out.println("LinkedList first: " + ((LinkedList<String>) linkedList).getFirst());

        // HashSet (unordered, unique) vs TreeSet (sorted, unique)
        Set<String> hashSet = new HashSet<>(arrayList);
        Set<String> treeSet = new TreeSet<>(arrayList);
        System.out.println("HashSet: " + hashSet);
        System.out.println("TreeSet (sorted): " + treeSet);

        // Queue (FIFO)
        Queue<String> taskQueue = new LinkedList<>();
        taskQueue.offer("Task-1");
        taskQueue.offer("Task-2");
        taskQueue.offer("Task-3");
        while (!taskQueue.isEmpty()) {
            System.out.println("Processing: " + taskQueue.poll());
        }

        // Iterator pattern (safe removal during iteration)
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().equals("SQL")) {
                it.remove();
            }
        }
        System.out.println("After Iterator removal: " + arrayList);
    }
}
