public class Main {
    public static void main(String[] args) {

        StockViewer p1 = new StockViewer("Tami Tan", "Microsoft");
        StockViewer p2 = new StockViewer("Tim Sruli", "Microsoft");
        StockViewer p3 = new StockViewer("Sima Dids", "Microsoft");
        Thread t1 = new Thread(p1);
        Thread t2 = new Thread(p2);
        Thread t3 = new Thread(p3);
        t1.start();
        t2.start();
        t3.start();

    }
}
