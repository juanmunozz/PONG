package pong;

import java.awt.*;

public class Marcador {
    public int puntosIzquierda = 0;
    public int puntosDerecha = 0;

    public void dibujar(Graphics2D g, int anchoPanel) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Consolas", Font.BOLD, 36));
        g.drawString(String.valueOf(puntosIzquierda), anchoPanel / 2 - 100, 50);
        g.drawString(String.valueOf(puntosDerecha), anchoPanel / 2 + 60, 50);
    }
}
