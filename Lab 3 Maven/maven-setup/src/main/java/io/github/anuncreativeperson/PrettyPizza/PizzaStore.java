package io.github.anuncreativeperson.PrettyPizza;

import java.util.Scanner;

class PizzaStore {
    public static void main(String[] args) {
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