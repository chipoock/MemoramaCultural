package vista;
import java.awt.*;
import javax.swing.*;
public class VentanaPrincipal{
	
		
	
	public VentanaPrincipal() {		
		
		
		//IMAGENE DE BOTONES
		
		int anchoBoton = 270;
		int altoBoton = 170;
		ImageIcon botonImg = new ImageIcon("src/media/botonMenu.png");
		
		Image botonTamano = botonImg.getImage().getScaledInstance(
		        anchoBoton, altoBoton, Image.SCALE_SMOOTH
		);
		ImageIcon iconoBoton = new ImageIcon(botonTamano);


	
		//BOTONES 
		
		JButton botonJugar = new JButton("Jugar", botonImg);
		botonJugar.setIcon(iconoBoton);
		
		JButton botonBiblioteca = new JButton("Biblioteca");
		botonBiblioteca.setIcon(iconoBoton);
		
		JButton botonCreditos = new JButton("Creditos");
		botonCreditos.setIcon(iconoBoton);
		
		JButton botonSalir = new JButton("Salir");
		botonSalir.setIcon(iconoBoton);

		
		JButton[] botones = { botonJugar, botonBiblioteca, botonCreditos, botonSalir };

		for (JButton b : botones) {
		    b.setPreferredSize(new Dimension(anchoBoton, altoBoton));

		    b.setHorizontalTextPosition(SwingConstants.CENTER);
		    b.setVerticalTextPosition(SwingConstants.CENTER);


		    b.setBorderPainted(false);
		    b.setFocusPainted(false);
		    b.setContentAreaFilled(false);
		}

		
		botonJugar.setAlignmentX(Component.CENTER_ALIGNMENT);
		botonBiblioteca.setAlignmentX(Component.CENTER_ALIGNMENT);
		botonCreditos.setAlignmentX(Component.CENTER_ALIGNMENT); 
		botonSalir.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		
		
		//PANEL BOTONES
		
		JPanel panelBotones = new JPanel();

		panelBotones.setOpaque(false);
		panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.Y_AXIS));
		
		panelBotones.add(Box.createVerticalGlue());
		panelBotones.add(botonJugar);
		panelBotones.add(Box.createVerticalStrut(2));
		panelBotones.add(botonBiblioteca);
		panelBotones.add(Box.createVerticalStrut(2));
		panelBotones.add(botonCreditos);
		panelBotones.add(Box.createVerticalStrut(2));
		panelBotones.add(botonSalir);
		panelBotones.add(Box.createVerticalGlue());
		

		
		//FONDO IZQUIERDO
		
		class PanelIzquierdoImg extends JPanel {

		    private Image imagenIzquierdo;

		    public PanelIzquierdoImg(String ruta) {
		        imagenIzquierdo = new ImageIcon(ruta).getImage();
		    }

		    @Override
		    protected void paintComponent(Graphics g) {
		        super.paintComponent(g);
		        g.drawImage(imagenIzquierdo, 0, 0, getWidth(), getHeight(), this);
		    }
		}

		PanelIzquierdoImg fondoIzquierdo= new PanelIzquierdoImg("src/media/descargar.png");
		
 		fondoIzquierdo.setPreferredSize(new Dimension(450,500 ));
		fondoIzquierdo.setLayout(new GridBagLayout());
		fondoIzquierdo.add(panelBotones);
		
		
		//IMAGEN DE FONDO PRINCIPAL
		
		
		class FondoEscalable extends JPanel {
		    private Image imagen;

		    public FondoEscalable(String ruta) {
		        imagen = new ImageIcon(ruta).getImage();
		        setLayout(new BorderLayout());
		    }

		    @Override
		    protected void paintComponent(Graphics g) {
		        super.paintComponent(g);
		        g.drawImage(imagen, 450, 0, getWidth(), getHeight(), this);
		    }
		}
		//MEMORAMA TITULO

		ImageIcon tituloImg = new ImageIcon("src/media/titulo.png");
		
		int ancho = 1600;
		int alto = 500;
		
		
		Image imagenEscalada = tituloImg.getImage().getScaledInstance(
		        ancho,alto,
		        Image.SCALE_SMOOTH		);
		
		ImageIcon iconoPequeno = new ImageIcon(imagenEscalada);
		

		JLabel tituloMem = new JLabel(iconoPequeno);
		tituloMem.setOpaque(false);
		tituloMem.setBorder(BorderFactory.createEmptyBorder(-180, 0, 0, 0));
		JPanel panelTitulo = new JPanel(new BorderLayout());
		panelTitulo.setOpaque(false);

		panelTitulo.add(tituloMem, BorderLayout.NORTH);


		
		
		
		FondoEscalable fondo = new FondoEscalable("src/media/fondoChido.jpg");
		fondo.add(fondoIzquierdo, BorderLayout.WEST);
		fondo.add(panelTitulo, BorderLayout.CENTER);
	
		

		
	
		
		//MENU PRINCIPAL
		JPanel menu = new JPanel(new BorderLayout());
		menu.add(fondo,BorderLayout.CENTER);
		     
        
		

	
		
		
		//-----CARDLAYOUT------ 
		
		CardLayout cardMenu = new CardLayout();
		JPanel panelContenedor = new JPanel(cardMenu);
		
		panelContenedor.add(menu,"Menu");
		
		Cartas panelJugar = new Cartas(cardMenu, panelContenedor);
		panelContenedor.add(panelJugar, "Jugar");
		
		VentanaBiblioteca panelBiblioteca = new VentanaBiblioteca(cardMenu, panelContenedor);
		panelContenedor.add(panelBiblioteca,"Biblioteca");
		
		
		VentanaCreditos panelCreditos = new VentanaCreditos(cardMenu, panelContenedor);
		panelContenedor.add(panelCreditos, "Creditos");

		
		
		botonJugar.addActionListener(e -> cardMenu.show(panelContenedor,"Jugar"));
		botonBiblioteca.addActionListener(e -> cardMenu.show(panelContenedor,"Biblioteca"));
		botonCreditos.addActionListener(e -> cardMenu.show(panelContenedor, "Creditos"));
		botonSalir.addActionListener(e -> System.exit(0));
		
		
		

		
			
		//FRAME (VENTANA PRINCIPAL)
		
		JFrame ventana = new JFrame("Memorama");
	
		
		ventana.setIconImage(new ImageIcon(getClass().getResource("/media/mariachi.png")).getImage());

		ventana.setSize(1920,1080);
		ventana.setLayout(new BorderLayout());
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setContentPane(panelContenedor);
		ventana.setVisible(true);

		
		
	}
}
