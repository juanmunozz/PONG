package pong;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.*;

public class paneljuego extends JPanel implements ActionListener {

    private final int FPS = 60;
    private Paleta paletaIzquierda, paletaDerecha;
    private Pelota pelota;
    private Marcador marcador;
    private Timer temporizador;
    private boolean enPausa = false;

    public paneljuego() {
        setBackground(Color.BLACK);
        setFocusable(true);

        addKeyListener(new Teclado());
        temporizador = new Timer(1000 / FPS, this);
        temporizador.start();
    }

 
    @Override
    public void addNotify() {
        super.addNotify();
        iniciarJuego();
    }

    private void iniciarJuego() {
        int anchoPaleta = 15, altoPaleta = 100;

        // paleta izquierda fija 
        paletaIzquierda = new Paleta(
            50,
            getHeight() / 2 - altoPaleta / 2,
            anchoPaleta,
            altoPaleta,
            KeyEvent.VK_W,
            KeyEvent.VK_S
        );

        // paleta derecha 50 px antes del borde 
        paletaDerecha = new Paleta(
            getWidth() - 50 - anchoPaleta,
            getHeight() / 2 - altoPaleta / 2,
            anchoPaleta,
            altoPaleta,
            KeyEvent.VK_UP,
            KeyEvent.VK_DOWN
        );

        // pelota en el centro
        pelota = new Pelota(
            getWidth() / 2 - 10,
            getHeight() / 2 - 10,
            20,
            20
        );

        marcador = new Marcador();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (paletaIzquierda != null && paletaDerecha != null && pelota != null) {
            paletaIzquierda.dibujar(g2);
            paletaDerecha.dibujar(g2);
            pelota.dibujar(g2);
            marcador.dibujar(g2, getWidth());
        }

        if (enPausa) {
            g2.setColor(new Color(255, 255, 255, 180));
            g2.setFont(new Font("Arial", Font.BOLD, 60));
            g2.drawString("PAUSA", getWidth() / 2 - 100, getHeight() / 2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!enPausa && pelota != null) {
            paletaIzquierda.actualizar(0, getHeight());
            paletaDerecha.actualizar(0, getHeight());
            pelota.actualizar();

            // rebote en paletas
            if (pelota.obtenerRectangulo().intersects(paletaIzquierda.obtenerRectangulo()) ||
                pelota.obtenerRectangulo().intersects(paletaDerecha.obtenerRectangulo())) {
                pelota.rebotarX();
            }

            // rebote en techo/piso
            if (pelota.y <= 0 || pelota.y + pelota.alto >= getHeight()) {
                pelota.rebotarY();
            }

            // puntos
            if (pelota.x < 0) {
                marcador.puntosDerecha++;
                reiniciarPosiciones();
            } else if (pelota.x > getWidth()) {
                marcador.puntosIzquierda++;
                reiniciarPosiciones();
            }
        }
        repaint();
    }

    private void reiniciarPosiciones() {
        // paleta izquierda centrada
        paletaIzquierda.y = getHeight() / 2 - paletaIzquierda.alto / 2;

        // paleta derecha a la derecha y centrada
        paletaDerecha.x = getWidth() - 50 - paletaDerecha.ancho;
        paletaDerecha.y = getHeight() / 2 - paletaDerecha.alto / 2;

        // pelota en el centro
        pelota.reiniciar(
            getWidth() / 2 - pelota.ancho / 2,
            getHeight() / 2 - pelota.alto / 2
        );
    }

    private class Teclado extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (paletaIzquierda != null && paletaDerecha != null) {
                paletaIzquierda.teclaPresionada(e);
                paletaDerecha.teclaPresionada(e);
            }
            if (e.getKeyCode() == KeyEvent.VK_P) {
                enPausa = !enPausa;
            }
            if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                System.exit(0);
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {
            if (paletaIzquierda != null && paletaDerecha != null) {
                paletaIzquierda.teclaLiberada(e);
                paletaDerecha.teclaLiberada(e);
            }
        }
    }
}
