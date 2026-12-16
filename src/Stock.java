public class Stock {
    double price;
    String name;


    public Stock(int price, String name){
        this.price = price;
        this.name = name;
    }
    public double getPrice(){
        price = (int) (Math.random() * 301) + 100;
        return this.price;
    }
}
