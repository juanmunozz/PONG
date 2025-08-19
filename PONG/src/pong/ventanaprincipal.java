package pong;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class ventanaprincipal extends JFrame {

    private JPanel panelContenido;

    public ventanaprincipal() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true); // sin bordes
        setExtendedState(JFrame.MAXIMIZED_BOTH); // pantalla completa

        panelContenido = new JPanel();
        panelContenido.setLayout(new BorderLayout());
        setContentPane(panelContenido);

        // agregar el panel del juego
        paneljuego panelJuego = new paneljuego();
        panelContenido.add(panelJuego, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        ventanaprincipal ventana = new ventanaprincipal();
        ventana.setVisible(true);
    }
}
