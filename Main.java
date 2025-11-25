class Main {
  public static void main(String[] args) {
    // Step 3: Create the map
        MyMap<String, Integer> creditHours = new MyHashMap<>();

        // Step 4: Insert the course → credit hour pairs
        creditHours.put("IT-1025", 3);
        creditHours.put("IT-1050", 3);
        creditHours.put("IT-1150", 3);
        creditHours.put("IT-2310", 3);
        creditHours.put("IT-2320", 4);
        creditHours.put("IT-2351", 4);
        creditHours.put("IT-2650", 4);
        creditHours.put("IT-2660", 4);
        creditHours.put("IT-2030", 4);

        // Step 5: Check whether the map contains the key
        System.out.println(creditHours.containsKey("IT-1025")); // expected true
        System.out.println(creditHours.containsKey("IT-2110")); // expected false

        // Step 6: Print all key-value entries
        for (MyMap.Entry<String, Integer> entry : creditHours.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // Step 7: Remove IT-2030 and IT-1150
        creditHours.remove("IT-2030");
        creditHours.remove("IT-1150");

        // Step 8: Print only the values
        for (Integer value : creditHours.values()) {
            System.out.println(value);
        }
    }
}