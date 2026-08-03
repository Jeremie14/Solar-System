import javax.swing.*;
import java.awt.*;
import view.Parameters;
import view.SystemDisplay;
import domain.Controleur;


public class Main {


    public static void main(String[] args) {

        JFrame window = new JFrame("Solar System Simulator");

        Controleur controleur = new Controleur();

        window.setSize(800, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.getContentPane().setBackground(Color.BLACK);

        /*Parameters parameter = new Parameters();
        window.add(parameter, BorderLayout.WEST);*/

        SystemDisplay systemDisplay = new SystemDisplay(controleur);
        window.add(systemDisplay, BorderLayout.CENTER);



        window.setVisible(true);
    }
}