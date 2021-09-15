package comp1140.ass2.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.junit.jupiter.api.Assertions.*;

//TODO Move and Step Testing (Olivia)
@Timeout(value = 1000, unit = MILLISECONDS)
public class MoveAndStepTest {

    @Test
    public void isValidTest() {
        // FIXME need to account for the fact than only tip/jump steps exist (Olivia)
        Location x; Location y;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                for (int k = 0; k < 7; k++) {
                    for (int l = 0; l < 7; l++) {
                        x = new Location(i, j); y = new Location(k, l);
                        // TODO @Olivia: This needs to be changed since we
                        //  actually need a State to test the step on.
                        // assertTrue(Step.isStepValid(x.toEncoding() + y.toEncoding()));
                    }
                }
            }
        }
        String[] falses = new String[]{null, "", "2", "1212", "a2b3c4", "$1a3"};
        for (String f:falses) {
            assertFalse(Location.isLocationWellFormed(f));
        }
    }

    @Test
    public void stepEncodingTest() {
        // FIXME need to account for the fact than only tip/jump steps exist (Olivia)
        Location x; Location y; Step stp;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                for (int k = 0; k < 7; k++) {
                    for (int l = 0; l < 7; l++) {
                        x = new Location(i, j); y = new Location(k, l);
                        stp = new Step(x.toEncoding() + y.toEncoding());
                        assertEquals(x.toEncoding() + y.toEncoding(), stp.toEncoding());
                    }
                }
            }
        }
    }

    @Test
    public void moveEncodingTest() {

    }

    @Test
    public void getEndingLocTest() {

    }

    @Test
    public void addStepTest() {

    }

}
