import java.util.*;

public class HashTable {

    static HashMap<String, Integer> users = new HashMap<>();
    static HashMap<String, Integer> attempts = new HashMap<>();

    static String mostAttempted = "";
    static int maxAttempts = 0;

    // check username availability
    public static boolean checkAvailability(String username) {

        attempts.put(username, attempts.getOrDefault(username, 0) + 1);

        int count = attempts.get(username);
        if (count > maxAttempts) {
            maxAttempts = count;
            mostAttempted = username;
        }

        return !users.containsKey(username);
    }

    // suggest alternative usernames
    public static List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            String suggestion = username + i;

            if (!users.containsKey(suggestion)) {
                suggestions.add(suggestion);
            }
        }

        String modified = username.replace("_", ".");
        if (!users.containsKey(modified)) {
            suggestions.add(modified);
        }

        return suggestions;
    }

    // get most attempted username
    public static String getMostAttempted() {
        return mostAttempted + " (" + maxAttempts + " attempts)";
    }

    public static void main(String[] args) {

        // existing usernames
        users.put("john_doe", 1);
        users.put("admin", 2);

        System.out.println("checkAvailability(john_doe) -> " + checkAvailability("john_doe"));
        System.out.println("checkAvailability(jane_smith) -> " + checkAvailability("jane_smith"));

        System.out.println("suggestAlternatives(john_doe) -> " + suggestAlternatives("john_doe"));

        checkAvailability("admin");
        checkAvailability("admin");

        System.out.println("getMostAttempted() -> " + getMostAttempted());
    }
}