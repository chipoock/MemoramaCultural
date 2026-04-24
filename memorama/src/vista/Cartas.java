package vista;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.*;
import javax.swing.Timer;
import java.util.*;

public class Cartas extends JPanel{
	
	
	//NOMBRE y DIMECIONES CARTAS
	private final String[] nombreCartas = {"mamut","danzaFolklor","guachimontones","maya","momia","charro","olmecas","danzaAzteca","diaMuertos","comida"};
	
	private final int filas = 4;
	private final int columnas = 5;
	private final int anchoCarta = 130;
	private final int altoCarta = 200;
	
	
	// IDENTIFICADOR DE CARTAS
	private static class CartaId{
		String nombre;
		ImageIcon imgMostrar;
		
		//CONSTRUCTOR DE CLASE CARTAID
		CartaId (String nombre, ImageIcon imgMostrar){
			this.nombre = nombre;
			this.imgMostrar = imgMostrar;
			
		}
		@Override 
		public String toString() {
			return nombre;
		} 
		
	}
	
	
	// CREACION DE MAZO DE CARTAS,BOTONES CARTAS Y IMAGEN_OCULTAR
	
	private final List<CartaId> mazoDeCartas = new ArrayList<>();
	
	private final List<JButton> botonesTablero = new ArrayList<>();
	
	
	
	private ImageIcon imgOcultar;
	
	
	
	
	// INTERFAZ
	JPanel PanelDimensiones = new JPanel(); 
	JLabel etiquetaEstado =  new JLabel();
	JButton botonReiniciar = new JButton();
	private Image fondoImagen;
	Image panelImg ;
	
	
	//VARIABLES PARA EL JUEGO
	
	int contadorErrores = 0;
	boolean juegoListo = false;
	
	JButton primerBoton = null;
	JButton segundoBoton = null;
	
	
	//TEMPORIZADOR QUE OCULTA LAS CARTAS
	
	private final Timer temporizadorOcultar = new Timer(1200, e -> ocultarCartasSeleccionadas());
	
	
	private CardLayout layout;
	private JPanel contenedor;
	
	
	@Override
	protected void paintComponent(Graphics g) {
	    super.paintComponent(g);

	    if (fondoImagen != null) {
	        g.drawImage(fondoImagen, 0, 0, getWidth(), getHeight(), this);
	    }
	}

	
	
	
	
	//CONSTRUCTOR
	public Cartas(CardLayout layout,JPanel contenedor) {
		this.layout = layout;
		this.contenedor = contenedor;
		
		
		setLayout(new BorderLayout());
		temporizadorOcultar.setRepeats(false);
		cargarRecursos();
		interfaz();
		iniciarRonda();
		
		
	}
	
	//-------------METODOS--------------
	
	
	
	//CARGAR RECURSOS (CREA LA IMAGEN,LE DA PROPIEDADES Y AñADE A MAZODECARTAS EL NOMBRE Y LA IMAGEN

	private void cargarRecursos() {
	
		for(String nombre : nombreCartas){
			
			Image img = new ImageIcon(getClass().getResource("/media/" + nombre + ".jpg")).getImage();
			
			ImageIcon tamanoImg = new ImageIcon(img.getScaledInstance(anchoCarta, altoCarta, Image.SCALE_SMOOTH));
			
			mazoDeCartas.add(new CartaId(nombre,tamanoImg));
		}
		
		
		
	// DUPLICAR CARTAS Y CREAR IMAGEN DE REVERSO
		
	mazoDeCartas.addAll(new ArrayList<>(mazoDeCartas));
	
	Image imgReverso = new ImageIcon(getClass().getResource("/media/reverso.png")).getImage();
	
	imgOcultar = new ImageIcon(imgReverso.getScaledInstance(anchoCarta, altoCarta, Image.SCALE_SMOOTH));

	
	//CARGAR IMAGEN DE FONDO

	fondoImagen = new ImageIcon(getClass().getResource("/media/fondoJuego.jpg")).getImage();
		
	panelImg = new ImageIcon(getClass().getResource("/media/fondoJuego.jpg")).getImage();

	
	}
	
	
	
	
	//______INTERFAZ_____
	
	private void interfaz() {
		
	
		setLayout(new BorderLayout());
		setOpaque(false);
			
		
		
		
		//PANEL SUPERIOR
		
		
		
		etiquetaEstado.setHorizontalAlignment(SwingConstants.CENTER);
		actualizarEtiquetaEstado();
		
		
		
		JPanel panelSuperior = new JPanel(new BorderLayout());
		panelSuperior.setBackground(new Color(245,138,51));
		
		
		add(panelSuperior,BorderLayout.NORTH);
		

		
		
		
		//PANEL DONDE VAN LAS CARTAS
		JPanel panelTablero = new JPanel(new GridLayout(filas,columnas,10,8));
	    panelTablero.setOpaque(false);

		
		
		//CREACION DE BOTONES Y ASIGNAMOS PROPIEDADES
		
		for(int i = 0 ; i < filas * columnas; i++) {
			
			JButton boton = new JButton();
			boton.setPreferredSize(new Dimension(anchoCarta, altoCarta));
			boton.setFocusable(false);
			boton.setIcon(imgOcultar);
			
			boton.setBorderPainted(false);
			boton.setContentAreaFilled(false);
			boton.setFocusPainted(false);
			boton.setDisabledIcon(imgOcultar);
			
			boton.putClientProperty("indice", i);
			boton.addActionListener(this :: alHacerClickCarta);
			
			botonesTablero.add(boton);
			
			panelTablero.add(boton);
			panelTablero.setOpaque(false);
			
			
		}
		
		//PANEL CENTRADO
		
		JPanel contenedorCentral = new JPanel(new GridBagLayout());
	    contenedorCentral.add(panelTablero);
	    contenedorCentral.setOpaque(false);

	    contenedorCentral.add(panelTablero);

	    add(contenedorCentral, BorderLayout.CENTER);

	    
		
		//BOTON REINICIAR
		botonReiniciar.setEnabled(false);
		botonReiniciar.addActionListener(e -> reiniciarJuego());
		
		botonReiniciar.setText("Reiniciar");
		botonReiniciar.setPreferredSize(new Dimension(100,30));
		
		JPanel panelDerecha = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		panelDerecha.setOpaque(false);

		panelDerecha.add(etiquetaEstado);
		panelDerecha.add(botonReiniciar);

		panelSuperior.add(panelDerecha, BorderLayout.EAST);
		
		
		//BOTON REGRESAR
         JButton regresar = new JButton("Regresar");
         regresar.addActionListener(e -> { layout.show(contenedor,"Menu"); });
         panelSuperior.add(regresar,BorderLayout.WEST);
         
         
		
		
	}
		
	
	
	
	
	
		//_____INICIAR RONDA_____
		
	
	
	private void iniciarRonda() {
	
		Collections.shuffle(mazoDeCartas, new Random());
		
		
		//ASOCIAR CADA BOTON A CADA CARTA
		
		for(int i = 0; i < botonesTablero.size() ; i++) {
			JButton b = botonesTablero.get(i);
			CartaId c = mazoDeCartas.get(i);
			b.setIcon(c.imgMostrar);
			b.putClientProperty("nombreCarta", c.nombre);
			
		}
		
		
		Timer t = new Timer(1500, e -> {
			for (JButton b : botonesTablero) {
				b.setIcon(imgOcultar);
				b.setEnabled(true);
			}
			juegoListo = true;
			botonReiniciar.setEnabled(true);
			
		});
		
		t.setRepeats(false);
		t.start();
		
		
	}
	
	
	
	// ______HACER CLICK A UNA CARTA______
	
	private void alHacerClickCarta(ActionEvent evento) {
	
		if(!juegoListo || temporizadorOcultar.isRunning()) return;

		JButton pulsado = (JButton) evento.getSource();
		
		if (!pulsado.isEnabled()) return; //IGNORAR SI EL BOTON ESTA PULSADO
		
		int indice = (int) pulsado.getClientProperty("indice");
		ImageIcon img = mazoDeCartas.get(indice).imgMostrar;
		pulsado.setIcon(img);
		pulsado.setDisabledIcon(img);
		
		//PRIMER BOTON
		
		if(primerBoton == null) {
			 
			primerBoton = pulsado;
			primerBoton.setEnabled(false);
			
			return;
		}
		
		
		//SEGUNDO BOTON
		
		if (segundoBoton == null && pulsado != primerBoton){
			segundoBoton = pulsado;
			segundoBoton.setEnabled(false);
			
			
			String nombre1 = (String) primerBoton.getClientProperty("nombreCarta");
			String nombre2 = (String) segundoBoton.getClientProperty("nombreCarta");
			
			
			if (nombre1.equals(nombre2)) {
				
				primerBoton = null;
				segundoBoton = null;
				
				
				// COMPROBACION DE SI SE ENCONTRARON TODAS LAS CARTAS
				
				Boolean todasEncontradas = true;
				for(JButton b : botonesTablero) {
					if (b.isEnabled()) {
						todasEncontradas = false;
						break;
						
					}
					
				}
				
				
				if(todasEncontradas) {
					
					juegoListo = false;
					etiquetaEstado.setText("Has GANADO, Errores: " + contadorErrores);
					
					botonReiniciar.setEnabled(true);
				
				}
			} else {
					
					contadorErrores++;
					actualizarEtiquetaEstado();
					temporizadorOcultar.restart();
					
				}
				
				
			}
		
		
	
	}
	
	
	//_______OCULTAR LAS CARTAS DESPUES DE SELECCIONARLAS______
	
	private void ocultarCartasSeleccionadas() {
		if (primerBoton != null) primerBoton.setIcon(imgOcultar);
		if (segundoBoton != null) segundoBoton.setIcon(imgOcultar);
		
		//REACTIVAR BOTONES
		
		if(primerBoton != null) primerBoton.setEnabled(true);
		if(segundoBoton != null) segundoBoton.setEnabled(true);
		
		primerBoton = null;
		segundoBoton = null;
		
	}

	
	
	private void actualizarEtiquetaEstado() {
		
		etiquetaEstado.setText("Errores:" + contadorErrores);
	}
	
	
	
	private void reiniciarJuego() {
		contadorErrores = 0;
		actualizarEtiquetaEstado();
		primerBoton = null;
		segundoBoton = null;
		juegoListo = false;
		iniciarRonda();
		
		
	}
	
	
		
	}
