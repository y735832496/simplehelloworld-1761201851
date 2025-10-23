* Main class for the SimpleHelloWorld project.
 */
public class Main {

    /**
     * Main method that prints 'Hello, World!' to the console.
     *
     * @param args Command line arguments (not used in this program).
     */
    public static void main(String[] args) {
        try {
            System.out.println("Hello, World!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}