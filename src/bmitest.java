import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.assertThrows;

public class bmitest {
    private bmi bmi;

    @Before
    public void setup() {
        bmi = new bmi();
    }

    @Test
    public void testCalculateBMIRejectsInvalidWeightAndHeight() {
        assertThrows(IllegalArgumentException.class,
                () -> bmi.calculateBMI(19.0, 99.0));
    }

    @Test
    public void testCalculateBMIRejectsValuesAboveAllowedLimits() {
        assertThrows(IllegalArgumentException.class,
                () -> bmi.calculateBMI(301.0, 251.0));
    }


}