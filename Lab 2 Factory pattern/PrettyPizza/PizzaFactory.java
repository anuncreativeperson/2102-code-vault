public class PizzaFactory{
    // This factory encapsulates the concrete pizza creation logic and returns each requested pizza as a PizzaMaking object.
    // The switch selects the correct implementation, so callers do not need to know which concrete class is instantiated.
    public PizzaMaking createChoice(String pizzatype){
        switch (pizzatype) {
            case "Cheese":
                System.out.println("You choose cheese");
                return new Cheesetype();
            case "Pepperoni":
                System.out.println("You choose pepperoni");
                return new Ptype();
            case "Gluten-Free":
                System.out.println("You choose Gluten-Free");
                return new GFtype();
            case "Greek":
                System.out.println("You choose Greek");
                return new Greektype();
            default:
                throw new IllegalArgumentException("Invalid pizza type: " + pizzatype);
        }
    }
}