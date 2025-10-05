public class SingletonExample {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            Singleton instance = Singleton.getInstance();
            System.out.println("Thread 1: " + instance.hashCode());
        });

        Thread t2 = new Thread(() -> {
            Singleton instance = Singleton.getInstance();
            System.out.println("Thread 2: " + instance.hashCode());
        });

        t1.start();
        t2.start();
    }
}

class Singleton {
    private static volatile Singleton instance;

    private Singleton() {
        System.out.println("Singleton instance created");
    }

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
