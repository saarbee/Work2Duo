public class StockViewer implements Runnable{
    String name;
    Stock ownedStock;

    public StockViewer(String name, String ownedStock){
        this.name = name;
        this.ownedStock = ownedStock;
    }

    @Override
    public void run() {
   int waitTime = (int) (Math.random() * 3001) + 1000;
        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(waitTime);
                } catch (InterruptedException e) {

                }
            System.out.println("name: "+name+", "+ownedStock+": "+ownedStock.getPrice());
        }
    }
}
