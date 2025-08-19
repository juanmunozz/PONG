package pong;

import java.awt.*;

public class Pelota {
    public int x, y, ancho, alto;
    private int velocidadX = 10;
    private int velocidadY = 8;

    public Pelota(int x, int y, int ancho, int alto) {
        this.x = x; this.y = y; this.ancho = ancho; this.alto = alto;
    }

    public void actualizar() {
        x += velocidadX;
        y += velocidadY;
    }

    public void dibujar(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.fillOval(x, y, ancho, alto);
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x, y, ancho, alto);
    }

    public void rebotarY() {
        velocidadY = -velocidadY;
    }

    public void rebotarX() {
        velocidadX = -velocidadX;
        
        // aumentar velocidad un 10% cada vez que rebota
        if (velocidadX > 0) {
            velocidadX += 1;
        } else {
            velocidadX -= 1;
        }

        if (velocidadY > 0) {
            velocidadY += 1;
        } else {
            velocidadY -= 1;
        }
    }


    public void reiniciar(int nuevoX, int nuevoY) {
        x = nuevoX; 
        y = nuevoY;
        velocidadX = (Math.random() < 0.5) ? 5 : -5;
        velocidadY = (Math.random() < 0.5) ? 4 : -4;
    }
}
