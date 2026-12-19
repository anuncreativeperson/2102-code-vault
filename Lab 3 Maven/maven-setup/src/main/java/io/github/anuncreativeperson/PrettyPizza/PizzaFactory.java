package io.github.anuncreativeperson.PrettyPizza;

public class PizzaFactory{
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