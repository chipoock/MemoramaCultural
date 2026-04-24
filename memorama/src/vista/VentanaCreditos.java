package vista;

import java.awt.*;
import javax.swing.*;

public class VentanaCreditos extends JPanel {

    private CardLayout cardMenu;
    private JPanel panelContenedor;
    private Image fondo;

    public VentanaCreditos(CardLayout cardMenu, JPanel panelContenedor) {
        this.cardMenu = cardMenu;
        this.panelContenedor = panelContenedor;

        fondo = new ImageIcon("src/media/fondo4.jpg").getImage();

        setLayout(new BorderLayout());
        setOpaque(false);

        // PANEL SUPERIOR 
        JPanel panelSuperior = new JPanel();
        panelSuperior.setOpaque(false);

        JButton botonRegresar = new JButton("Regresar");
        botonRegresar.setPreferredSize(new Dimension(150, 50));
        botonRegresar.setFocusPainted(false);
        botonRegresar.setContentAreaFilled(false);
        botonRegresar.setBorderPainted(true);

        panelSuperior.add(botonRegresar);
        add(panelSuperior, BorderLayout.NORTH);

        // PANEL CENTRAL
        JPanel panelCentro = new JPanel();
        panelCentro.setOpaque(false);

        JLabel textoCreditos = new JLabel(
        	    "<html>" +
        	        "Isaac de Jesus Rivas Garcia | 219201686 <br><br>" +
        	        "Ingenieria en Ciencias Computacionales<br><br>" +
        	        "Mtra. MARISELA MIRELES MERCADO<br><br>" +
        	        "Materia: Programacion Orientada a Objetos" +
        	    "</html>"
        	);

        	textoCreditos.setHorizontalAlignment(SwingConstants.CENTER);

        panelCentro.add(textoCreditos);
        add(panelCentro, BorderLayout.CENTER);

        //BOTON REGRESAR
        botonRegresar.addActionListener(e -> cardMenu.show(panelContenedor, "Menu"));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(fondo, 0, 0, getWidth(), getHeight(), this);
    }
}



