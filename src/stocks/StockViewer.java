package stocks;

import assig2_2.StockServer;

public class StockViewer implements Runnable{

    private String name;
    private assig2_2.StockServer.Stock stock;
    private assig2_2.StockServer server;

    public StockViewer(String name, assig2_2.StockServer server, StockServer.Stock stock){
        this.name = name;
        this.server = server;
        this.stock = stock;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            int waitTime = (int) (Math.random() * 2001) + 1000;
            System.out.println("name: "+name+", "+  stock  + " Stock: "+ server.GetStock(stock) + " USD");
            try {
                Thread.sleep(waitTime);
                } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
                }
        }
    }
}
