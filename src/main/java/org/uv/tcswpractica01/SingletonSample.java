/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author leo
 */
public class SingletonSample {
    private static SingletonSample instancia=null;
    public static int a;
    public static void principal(){
           Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "Metodo");
    }
    static{
        //Investigar
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "Bloque");

    }
    
}
