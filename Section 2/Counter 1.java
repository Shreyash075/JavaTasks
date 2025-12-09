package session2;


public class Counter {

    // Static variable shared among all instances
    private static int count = 0;

    // Constructor increments the static count
    public Counter() {
        count++;
    }

    // Static method to get the current count
    public static int getCount() {
        return count;
    }

    public static void main(String[] args) {
        // Create multiple Counter objects
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        Counter vc = new Counter();
        // Access the shared static variable
        System.out.println("Number of Counter objects created: " + Counter.getCount());
    }
}
