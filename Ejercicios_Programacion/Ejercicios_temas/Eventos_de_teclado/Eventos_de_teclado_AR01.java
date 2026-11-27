import javax.swing.JFrame;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Eventos_de_teclado_AR01 extends JFrame implements KeyListener {

    public Eventos_de_teclado_AR01() {

        addKeyListener(this);

        setSize(400, 300);
        setVisible(true);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("Tecla presionada");
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("Tecla soltada");
    }

    @Override
    public void keyTyped(KeyEvent e) {
        System.out.println("Tecla escrita");
    }

    public static void main(String[] args) {

        new Eventos_de_teclado_AR01();

    }
}