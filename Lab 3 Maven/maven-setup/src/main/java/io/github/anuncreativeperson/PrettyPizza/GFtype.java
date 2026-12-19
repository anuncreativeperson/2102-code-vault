package io.github.anuncreativeperson.PrettyPizza;

public class GFtype implements PizzaMaking {
@Override 
    public void prepare() {
        System.out.println("How do you even prepare this?");
    }
    public void bake() {
        System.out.println("The bake of the instructions say 520 degrees F");
    }

    public void cut(){
        System.out.println("Cutting through no gluten");
    }
    public void box(){
        System.out.println("We packed it up with 4 different sauces");
    }
}
