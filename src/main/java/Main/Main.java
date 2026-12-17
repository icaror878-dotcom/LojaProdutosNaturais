
package Main;

import view.TelaPrincipal;

public class Main {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {

            TelaPrincipal tela = new TelaPrincipal();

            tela.setVisible(true);

        });
    }
}
