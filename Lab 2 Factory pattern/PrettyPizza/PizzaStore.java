import java.util.Scanner;

class PizzaStore {
    public static void main(String[] args) {
        // The Factory Pattern lets the store request a pizza by type without constructing the concrete pizza class directly.
        // PizzaFactory chooses the appropriate PizzaMaking object, while the store only calls the common preparation operations.
        Scanner scn = new Scanner(System.in);
        System.out.println("Please write your option exactly as it is written, it is case-sensitive!");
        System.out.println("Please pick from:" + '\n' + "Pepperoni" + '\n'
        + "Cheese" + '\n' + "Gluten-Free" + '\n'  + "Greek");
        String pizzatype = scn.nextLine();
        PizzaFactory PF =  new PizzaFactory();
        PizzaMaking Pizza = PF.createChoice(pizzatype);
        Pizza.prepare();
        Pizza.bake();
        Pizza.cut();
        Pizza.box();
    }
}