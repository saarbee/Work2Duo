package stocks;

public class StockUpdateThread implements Runnable{
    private assig2_2.StockServer server;

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
        for (assig2_2.StockServer.Stock s : assig2_2.StockServer.Stock.values()) {
            int value = (int) (Math.random() * 401) + 100;
            server.UpdateStock(s,value);
        }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

    }

    public StockUpdateThread(assig2_2.StockServer server){
        this.server = server;
    }
}
