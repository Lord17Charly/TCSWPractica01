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
public class DespedidaI implements IMensaje{

    @Override
    public void imrpimir() {
           Logger.getLogger(DespedidaI.class.getName()).log(Level.INFO, "Adios ...");

    }
    
}
