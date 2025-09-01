public class SimpleThread {
    
    public static void main(String[] args) {
        System.out.println("Iniciando 5 threads...");
        
        for (int i = 0; i < 5; i++) {
            new Thread(() -> {
                // Usando threadId() do Java 21
                long tid = Thread.currentThread().threadId();
                System.out.println("Thread TID: " + tid);
            }).start();
        }
    }
}