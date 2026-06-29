class Shared {
    int data;
    boolean produced = false;

    synchronized void produce(int value) {
        while (produced) try { wait(); } catch (Exception e) {}
        data = value;
        System.out.println("Produced: " + data);
        produced = true;
        notify();
    }

    synchronized void consume() {
        while (!produced) try { wait(); } catch (Exception e) {}
        System.out.println("Consumed: " + data);
        produced = false;
        notify();
    }
}

class Producer extends Thread {
    Shared s;
    Producer(Shared s) { this.s = s; }
    public void run() {
        for (int i = 1; i <= 2; i++) s.produce(i);
    }
}

class Consumer extends Thread {
    Shared s;
    Consumer(Shared s) { this.s = s; }
    public void run() {
        for (int i = 1; i <= 2; i++) s.consume();
    }
}

public class Main {
    public static void main(String[] args) {
        Shared s = new Shared();
        new Producer(s).start();
        new Consumer(s).start();
    }
}
