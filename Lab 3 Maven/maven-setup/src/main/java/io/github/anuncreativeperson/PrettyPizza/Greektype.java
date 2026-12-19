package io.github.anuncreativeperson.PrettyPizza;

public class Greektype implements PizzaMaking {
@Override    
    public void prepare() {
        System.out.println("Adding the veggies on the GreekPizza");
    }
    public void bake() {
        System.out.println("Baking at 525 Celcius");
    }

    public void cut(){
        System.out.println("Cutting through the ashes");
    }
    public void box(){
        System.out.println("Enjoy your tasty....wow we messed up");
    }
}