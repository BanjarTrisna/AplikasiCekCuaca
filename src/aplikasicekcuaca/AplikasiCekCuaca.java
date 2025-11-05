/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package aplikasicekcuaca;

/**
 *
 * @author brili
 */
public class AplikasiCekCuaca {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Kode ini memastikan GUI dijalankan dengan aman di Event Dispatch Thread (EDT).
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Baris ini adalah KUNCI! Memanggil CuacaFrame dan membuatnya terlihat.
                new CuacaFrame().setVisible(true); 
            }
        });
    }
}
