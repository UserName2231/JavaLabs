package lab3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VectorTest {

    @Test
    public void testModule() {
        Vector v = new Vector(3, 4, 0);
        assertEquals(5.0, v.module(), 0.0001);
    }

    @Test
    public void testScalarProduct() {
        Vector v1 = new Vector(1, 2, 3);
        Vector v2 = new Vector(4, 5, 6);
        assertEquals(32.0, v1.scalarProduct(v2), 0.0001);
    }

    @Test
    public void testAddAndSubtract() {
        Vector v1 = new Vector(1, 2, 3);
        Vector v2 = new Vector(4, 5, 6);

        Vector sum = v1.add(v2);
        assertEquals(5.0, sum.getX(), 0.0001);
        assertEquals(7.0, sum.getY(), 0.0001);
        assertEquals(9.0, sum.getZ(), 0.0001);

        Vector diff = v2.subtract(v1);
        assertEquals(3.0, diff.getX(), 0.0001);
        assertEquals(3.0, diff.getY(), 0.0001);
        assertEquals(3.0, diff.getZ(), 0.0001);
    }
}