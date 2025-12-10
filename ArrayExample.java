public class ArrayExample {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30};

        try {
            // Trying to access index 5 (which doesn't exist)
            System.out.println("Value: " + numbers[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: You tried to access an invalid array index!");
        }

        System.out.println("Program continues...");
    }
}
