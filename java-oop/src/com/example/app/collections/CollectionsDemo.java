package com.example.app.collections;

import java.util.*;

public class CollectionsDemo {

    public static void main(String[] args) {
        System.out.println("=== COLLECTIONS FRAMEWORK DEMO ===\n");

        listDemo();
        setDemo();
        mapDemo();
        choosingTheRightCollection();
    }

    static void listDemo() {
        System.out.println("--- LIST: Ordered, allows duplicates ---");
        List<String> roles = new ArrayList<>();
        roles.add("USER");
        roles.add("ADMIN");
        roles.add("USER"); // duplicate allowed
        roles.add("MODERATOR");

        System.out.println("All roles: " + roles);
        System.out.println("First role: " + roles.get(0));
        System.out.println("Size: " + roles.size());

        roles.set(1, "SUPER_ADMIN"); // replace by index
        System.out.println("After replacing index 1: " + roles);

        roles.remove("USER"); // removes first occurrence
        System.out.println("After removing first 'USER': " + roles);

        // Iterating
        System.out.println("Enhanced for loop:");
        for (String role : roles) {
            System.out.println("  - " + role);
        }
        System.out.println();
    }

    static void setDemo() {
        System.out.println("--- SET: Unique elements only ---");
        Set<String> tags = new HashSet<>();
        tags.add("java");
        tags.add("spring");
        tags.add("java");     // ignored — duplicate
        tags.add("backend");

        System.out.println("Tags (HashSet, unordered): " + tags);
        System.out.println("Size: " + tags.size()); // 3, not 4
        System.out.println("Contains 'java': " + tags.contains("java"));

        // TreeSet: sorted order
        Set<String> sortedTags = new TreeSet<>(tags);
        System.out.println("Tags (TreeSet, sorted): " + sortedTags);

        // Deduplication pattern — convert list to set
        List<String> names = List.of("Asha", "Ravi", "Asha", "Meera", "Ravi");
        Set<String> uniqueNames = new LinkedHashSet<>(names); // preserves insertion order
        System.out.println("Original list: " + names);
        System.out.println("Deduplicated (LinkedHashSet): " + uniqueNames);
        System.out.println();
    }

    static void mapDemo() {
        System.out.println("--- MAP: Key-Value pairs ---");
        Map<Long, String> userMap = new HashMap<>();
        userMap.put(1L, "Alice");
        userMap.put(2L, "Bob");
        userMap.put(3L, "Charlie");

        System.out.println("User 1: " + userMap.get(1L));
        System.out.println("Contains key 2: " + userMap.containsKey(2L));
        System.out.println("Contains value 'Dave': " + userMap.containsValue("Dave"));
        System.out.println("Size: " + userMap.size());

        // Overwrite existing key
        userMap.put(1L, "Alice Updated");
        System.out.println("After updating key 1: " + userMap.get(1L));

        // Useful methods
        userMap.putIfAbsent(4L, "Dave");   // only adds if key absent
        String removed = userMap.remove(3L);
        System.out.println("Removed: " + removed);

        // Iterating over entries
        System.out.println("All entries:");
        for (Map.Entry<Long, String> entry : userMap.entrySet()) {
            System.out.println("  ID " + entry.getKey() + " -> " + entry.getValue());
        }

        // getOrDefault — avoids null checks
        String unknown = userMap.getOrDefault(99L, "NOT FOUND");
        System.out.println("ID 99: " + unknown);
        System.out.println();
    }

    static void choosingTheRightCollection() {
        System.out.println("--- CHOOSING THE RIGHT COLLECTION ---");
        System.out.println("Need ordered + duplicates?       -> ArrayList");
        System.out.println("Need unique elements?            -> HashSet");
        System.out.println("Need unique + sorted?            -> TreeSet");
        System.out.println("Need key-value lookup?           -> HashMap");
        System.out.println("Need sorted key-value?           -> TreeMap");
        System.out.println("Need insertion-order key-value?  -> LinkedHashMap");
    }
}
