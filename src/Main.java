import gui.LoginWindow;
import javax.swing.SwingUtilities;

/**
 * Main – application entry point.
 * Launches the Society Management System GUI on the Event Dispatch Thread (EDT).
 *
 * Run command:
 *   javac -d out/  src/models/*.java src/dao/*.java src/utils/*.java src/gui/*.java Main.java
 *   java  -cp out  Main
 */
public class Main {
    public static void main(String[] args) {
        // All Swing operations must run on the EDT
        SwingUtilities.invokeLater(LoginWindow::new);
    }
}
