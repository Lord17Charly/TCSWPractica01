/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica01;

/**
 *
 * @author carlos
 */
public class SingletonSampleDos {
   private static SingletonSampleDos sin = null;
   
   public static SingletonSampleDos getInstance() {
       if(sin==null){
           sin=new SingletonSampleDos();
           
       }
       return sin;
   }
    
}
