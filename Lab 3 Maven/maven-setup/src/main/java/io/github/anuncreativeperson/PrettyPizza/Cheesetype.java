package io.github.anuncreativeperson.PrettyPizza;

public class Cheesetype implements PizzaMaking {
@Override     
    public void prepare() {
        System.out.println("Fresh ingredients makes great pizza");
    }
    
    public void bake() {
        System.out.println("Baking at 550 degrees F");
    }

    public void cut(){
        System.out.println("Cutting through the cheese and tomato");
    }
    public void box(){
        System.out.println("Ordinary pizza for an ordinary choice");
    }
}
