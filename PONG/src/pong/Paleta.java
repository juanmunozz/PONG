package pong;

import java.awt.*;
import java.awt.event.KeyEvent;

public class Paleta {
    public int x, y, ancho, alto;
    private int velocidad = 14;
    private int direccionY = 0;
    private final int teclaArriba, teclaAbajo;

    public Paleta(int x, int y, int ancho, int alto, int teclaArriba, int teclaAbajo) {
        this.x = x; this.y = y; this.ancho = ancho; this.alto = alto;
        this.teclaArriba = teclaArriba; this.teclaAbajo = teclaAbajo;
    }

    public void actualizar(int minY, int maxY) {
        y += direccionY;
        if (y < minY) y = minY;
        if (y + alto > maxY) y = maxY - alto;
    }

    public void dibujar(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.fillRoundRect(x, y, ancho, alto, 8, 8);
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x, y, ancho, alto);
    }

    public void teclaPresionada(KeyEvent e) {
        if (e.getKeyCode() == teclaArriba) direccionY = -velocidad;
        if (e.getKeyCode() == teclaAbajo) direccionY = velocidad;
    }

    public void teclaLiberada(KeyEvent e) {
        if (e.getKeyCode() == teclaArriba || e.getKeyCode() == teclaAbajo) direccionY = 0;
    }
}
