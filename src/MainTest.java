* It contains the Main class which is responsible for printing 'Hello, World!' to the console.
 */
package MainModule;

/**
 * Main class is the entry point of the application.
 * It contains the main method which prints 'Hello, World!' to the console.
 */
public class Main {

    /**
     * The main method is the entry point of the program.
     * It prints 'Hello, World!' to the console.
     *
     * @param args Command line arguments (not used in this program)
     */
    public static void main(String[] args) {
        try {
            System.out.println("Hello, World!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}