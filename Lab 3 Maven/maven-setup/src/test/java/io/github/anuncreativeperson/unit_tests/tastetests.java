package io.github.anuncreativeperson.unit_tests;


import org.junit.Test;
import io.github.anuncreativeperson.PrettyPizza.PizzaFactory;
import io.github.anuncreativeperson.PrettyPizza.PizzaMaking;
import static org.junit.Assert.*;

public class tastetests {
    @Test
    public void  simpleTest() {
        assertEquals(2, 1+1);
    }

    @Test
    public void invalidchoicehasanerror() {
        String pizzatype = "asddgjn";
        PizzaFactory PF =  new PizzaFactory();
        assertThrows(IllegalArgumentException.class,
            () -> {
                PizzaMaking Pizza = PF.createChoice(pizzatype);
            }
        );
    }
    
    @Test
    public void pizzaIsCaseSensitive() {
        String pizzatype = "greek";
        PizzaFactory PF =  new PizzaFactory();
        assertThrows(IllegalArgumentException.class,
            () -> {
                PizzaMaking Pizza = PF.createChoice(pizzatype);
            }
        );
    }
    
    @Test
    public void CheesePizzaisNotCheesePizza() {
        String pizzatype = "Cheese";
        PizzaFactory PF =  new PizzaFactory();
        PizzaMaking Pizza = PF.createChoice(pizzatype);
        assertNotSame("Both print Cheese Objects",Pizza, PF.createChoice("Cheese"));
    }
}
