public class Coffee extends Drink {
    protected boolean hasMilk;
    public Coffee(String id, String name, double price, boolean hasMilk) {
        super(id, name, price);
        this.hasMilk = hasMilk;
    }

    @Override
    public double calculatePrice() {
        return hasMilk ? (price + 5000) : price;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        String type = hasMilk ? "Có sữa\n" : "Không sữa";
        System.out.print(type);
    }
}