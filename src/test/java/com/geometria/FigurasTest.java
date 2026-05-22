package com.geometria;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FigurasTest {

    @Test
    void testAreaRectangulo() {

        Rectangulo r = new Rectangulo(4, 5);

        assertEquals(20, r.area());
    }

    @Test
    void testPerimetroRectangulo() {

        Rectangulo r = new Rectangulo(4, 5);

        assertEquals(18, r.perimetro());
    }

    @Test
    void testAreaTriangulo() {

        Triangulo t = new Triangulo(6, 4, 3, 4, 5);

        assertEquals(12, t.area());
    }

    @Test
    void testPerimetroTriangulo() {

        Triangulo t = new Triangulo(6, 4, 3, 4, 5);

        assertEquals(12, t.perimetro());
    }

    @Test
    void testAreaCirculo() {

        Circulo c = new Circulo(2);

        assertEquals(Math.PI * 4, c.area(), 0.001);
    }

    @Test
    void testPerimetroCirculo() {

        Circulo c = new Circulo(2);

        assertEquals(2 * Math.PI * 2, c.perimetro(), 0.001);
    }
}