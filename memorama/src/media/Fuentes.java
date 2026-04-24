package media;
import java.awt.*;
import java.io.*;
import javax.swing.*;
public class Fuentes {
	
	
	public static void fuente(String rutaFuente, float tamaño) {
        try {

        	InputStream is = Fuentes.class.getResourceAsStream(rutaFuente);
            Font base = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(tamaño);

            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(base);


            UIManager.put("Button.font", base);
            UIManager.put("Label.font", base);
            UIManager.put("TextField.font", base);
            UIManager.put("TextArea.font", base);
            UIManager.put("Menu.font", base);
            UIManager.put("MenuItem.font", base);
            UIManager.put("CheckBox.font", base);
            UIManager.put("ComboBox.font", base);
            UIManager.put("List.font", base);
            UIManager.put("Table.font", base);
            UIManager.put("TabbedPane.font", base);
            UIManager.put("TitledBorder.font", base);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(" Error cargando la fuente global.");
        }
    }
}
