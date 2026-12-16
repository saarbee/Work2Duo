import assig2_2.StockServer;

public class Main {
    public static void main(String[] args) {

        assig2_2.StockServer server = new assig2_2.StockServer();

        StockViewer p1 = new StockViewer("Tami Tan", server, assig2_2.StockServer.Stock.MICROSOFT);
        StockViewer p2 = new StockViewer("Tim Sruli", server, assig2_2.StockServer.Stock.APPLE);
        StockViewer p3 = new StockViewer("Sima dids", server, assig2_2.StockServer.Stock.GOOGLE);

        StockUpdateThread s1 = new StockUpdateThread(server);
        Thread s2 = new Thread(s1);
        s2.start();
        Thread t1 = new Thread(p1);
        Thread t2 = new Thread(p2);
        Thread t3 = new Thread(p3);
        t1.start();
        t2.start();
        t3.start();

    }
}
