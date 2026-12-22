import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CylinderTest {

    @Test
    public void testThatTheDefaultValueForHeightAndRadiusIsOne(){
        Cylinder cylinder = new Cylinder();

        assertEquals(1, cylinder.getRadius());
        assertEquals(1, cylinder.getHeight());
    }

    @Test
    public void testThatRadiusSizeCanBeChanged(){
        Cylinder cylinder = new Cylinder();

        cylinder.setRadius(5);

        assertEquals(5, cylinder.getRadius());
    }

    @Test
    public void testThatTheHeightCanBeChanged(){
        Cylinder cylinder = new Cylinder();

        cylinder.setHeight(5);

        assertEquals(5, cylinder.getHeight());
    }

    @Test
    public void testThatTheRadiusCannotBeNegative(){
        Cylinder cylinder = new Cylinder();

        cylinder.setRadius(-4);

        assertEquals(1, cylinder.getRadius());

        cylinder.setRadius(0);

        assertEquals(1, cylinder.getHeight());
    }

    @Test
    public void testThatTheHeightCannotBeNegative(){
        Cylinder cylinder = new Cylinder();

        cylinder.setHeight(-3);

        assertEquals(1, cylinder.getHeight());

        cylinder.setHeight(0);

        assertEquals(1, cylinder.getHeight());
    }

    @Test
    public void testThatTheVolumeIsCalculatedCorrectly(){
        Cylinder cylinder = new Cylinder();

        cylinder.setRadius(4);
        cylinder.setHeight(6);

        assertEquals(301.44, cylinder.cylinderVolume());
    }
}
