
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import uwcse.graphics.GWindow;
import uwcse.graphics.ImageShape;

/**
 * Este metodo sirve para llamar a una imagen en el package de imagenes y crea
 * un escenario que sera utilizado en el trailer.
 *
 */
public class MissMe {

    public MissMe(int x, int y) throws IOException {
        try {
            _FondoP = ImageIO.read(this.getClass().getClassLoader().getResource("imagenes" + File.separator + Fondo));
            _fondo = new ImageShape(_FondoP, x, y);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Este metodo sirve para añadir la imagen a la pantalla
     *.
     * @param w
     */
    public void ponerMiss(GWindow w) {

        _fondo.addTo(w);
    }

    private String Fondo = "missme.jpg";
    private Image _FondoP;
    private ImageShape _fondo;
}