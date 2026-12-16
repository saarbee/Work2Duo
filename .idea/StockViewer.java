public class StockViewer implements Runnable{
    String name;
    String ownedStock;

    public StockViewer(String name, String ownedStock){
        this.name = name;
        this.ownedStock = ownedStock;
    }

    @Override
    public void run() {
   //     int rand = Math.random();
        for (int i = 0; i < 10; i++) {
           // wait();
            System.out.println(name +" is viewing stocks");
        }
    }
}
