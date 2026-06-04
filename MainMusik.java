/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum_06042026;

/**
 *
 * @author ACER
 */
public class MainMusik {
    public static void main(String[] args){
      Gitar gitar = new Gitar(6,"Gitar Classic", "Petik");
      Keyboard keyboard = new Keyboard(true, "Yamaha PSR", "Elektronik");
    
      System.out.println("==========Info Gitar==========");
      gitar.info();
      gitar.mainkan();
      gitar.stem();
      
      System.out.println("==========Info Keyboard==========");
      keyboard.info();
      keyboard.nyalakan();
      keyboard.mainkan();
      keyboard.stem();
      keyboard.matikan();
    
    
    }
    
    
    
}
