package io.github.anuncreativeperson.PrettyPizza;

public class Ptype implements PizzaMaking {
@Override     
    public void prepare() {
        System.out.println("Fresh ingredients makes great pizza");
    }
    public void bake() {
        System.out.println("Baking at 550 degrees F");
    }

    public void cut(){
        System.out.println("Cutting through the cheese and tomato AND pepperoni");
    }
    public void box(){
        System.out.println("Enjoy your tasty Pizza");
    }
}