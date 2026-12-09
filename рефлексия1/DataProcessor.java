public class DataProcessor {

    public void process() {
        Thread thread = new Thread(() ->
                System.out.println("Processing in background...")
        );

        thread.start();
    }
}
