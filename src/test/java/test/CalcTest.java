package test;
import org.testng.annotations.Test;
import org.testng.Assert;
public class CalcTest {
	@Test
    void testAddPositiveNumbers() {
        Calc app = new Calc();
        Assert.assertEquals(5, app.add(2, 3), "2 + 3 should equal 5");
    }

    @Test
    void testAddNegativeNumbers() {
        Calc app = new Calc();
        Assert.assertEquals(-5, app.add(-2, -3), "-2 + -3 should equal -5");
    }
}
