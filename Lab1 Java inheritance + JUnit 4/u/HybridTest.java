import org.junit.Test;
import static org.junit.Assert.*;

// Unit and edge tests for Hybrid MPG and MPGe calculations.

public class HybridTest {

    @Test
    public void fiftyFiveDividedByElevenEqualsFive() {
        Hybrid MPG = new Hybrid();
        MPG.setMilesfromGas(55);
        MPG.setGallonsfromGas(11);
        assertEquals(5.0, MPG.calcgasMPG(), 0);
    }

    @Test
    public void negativeMilesCheck() {
        Hybrid MPG = new Hybrid();
        assertThrows(IllegalArgumentException.class,
            () -> MPG.setMilesfromGas(-19));
        MPG.setGallonsfromGas(400);
    }

    @Test
    public void negativeGallonsCheck() {
        Hybrid MPG = new Hybrid();
        MPG.setMilesfromGas(400);
        assertThrows(IllegalArgumentException.class,
            () -> MPG.setGallonsfromGas(-100));
    }

    @Test
    public void electricMilesAndKWhCalculateMPGe() {
        Hybrid MPGe = new Hybrid();
        MPGe.setElectricMiles(120);
        MPGe.setTotalkWh(33.7);
        assertEquals(120, MPGe.calcMPGe(), 0);
    }

    @Test
    public void negativeElectricMilesCheck() {
        Hybrid MPGe = new Hybrid();
        assertThrows(IllegalArgumentException.class,
            () -> MPGe.setElectricMiles(-5));
        MPGe.setTotalkWh(400);
    }

    @Test
    public void negativeKWhCheck() {
        Hybrid MPGe = new Hybrid();
        MPGe.setElectricMiles(400);
        assertThrows(IllegalArgumentException.class,
            () -> MPGe.setTotalkWh(-5));
    }
}
