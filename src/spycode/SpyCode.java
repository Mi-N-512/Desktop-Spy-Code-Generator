/*Contributor 03/15/2021 question1 spycode working for me
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package spycode;

import javax.swing.JOptionPane;

/**
 *
 * @author Contributor
 */
public class SpyCode {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
        
          String cityname= JOptionPane.showInputDialog("Plese enter the city name.");
        String namevowels= JOptionPane.showInputDialog("Plese enter the vowels of the persons name in order.");
         String nameconsonants= JOptionPane.showInputDialog("Plese enter the consonants of the persons name in order.");
         
        namevowels = namevowels.toUpperCase();
        nameconsonants = nameconsonants.toUpperCase();
        cityname = cityname.substring(1,3).toUpperCase();
        
        
        System.out.println(nameconsonants+namevowels+cityname);
        
        
      /*  String name = JOptionPane.showInputDialog("Enter name of the person.").toUpperCase();
        String name2 = "";
        int posa = 0;
        int pose =0;
        int posi =0;
        int poso =0;
        int posu;
        // replace each letter by finding it in the name
        posa = name.indexOf("A");
        pose = name.indexOf("E");
        posi = name.indexOf("I");
        poso = name.indexOf("O");
        posu = name.indexOf("U");
          
        if (name.contains(posa + pose + posi + poso + posu)) {
            name.replace(posa + pose + posi + poso + posu, ' ') == name2;
        } else {
            System.out.println(name+cityname);
        }
        System.out.println(name + name2 + cityname);
        */
        
      
    }
    
}
