/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projetpharma;

/**
 *
 * @author Aaron_LOTOLA
 */
public class Execution {
   public static void main(String[] args) throws InterruptedException{
       Accueil ac = new Accueil();
       ac.setVisible(true);
       ac.setLocationRelativeTo(null);
       for (int i = 0; i <= 100; i++) {
           Accueil.jProgressBar1.setValue(i);
           ac.jLabel14.setText(String.valueOf(i)+"%");
           Thread.sleep(60);
       }
        Login log = new Login();
        log.setVisible(true);
        log.setLocationRelativeTo(null);
        ac.dispose();
   }
}
