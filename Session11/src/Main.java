//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Drink[] drinks = new Drink[3];
        drinks[0] = new Coffee("1A", "Bạc sỉu", 30000, true);
        drinks[1] = new FruitJuice("3B", "Nước cam", 40000, 10);

        for (int i = 0; i < drinks.length; i++) {
            if (drinks[i] != null) {
                drinks[i].displayInfo();
                    if (drinks[i] instanceof IMixable) {
                        ((IMixable) drinks[i]).mix();
                    }
                } else {
                    System.out.println("ID " + i + ": Không có đồ uống.");
                }
        }
    }
}