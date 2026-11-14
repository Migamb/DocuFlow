package docuflow;

import controlador.ControladorDocuFlow;
import vista.FrmPrincipal;

public class DocuFlow {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                ControladorDocuFlow controlador = new ControladorDocuFlow();
                controlador.cargarDatosIniciales();

                FrmPrincipal ventanaPrincipal = new FrmPrincipal(controlador);
                ventanaPrincipal.setVisible(true);
            }
        });
    }
}