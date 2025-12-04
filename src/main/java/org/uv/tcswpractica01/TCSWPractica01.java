
package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *º
 * @author carlos
 */
public class TCSWPractica01 {

    public static void main(String[] args) {
        ConexionDB con = ConexionDB.getInstance();
        String sql = "ingrese in empleados ( clave,nombre,direccion,telefono )"
                + "('40','Gabrel', 'Av. 233', '717')";
        boolean res=con.exectute(sql);
        if(res)
            Logger.getLogger(TCSWPractica01.class.getName()).log(Level.INFO, "se Guardo");
        else
            Logger.getLogger(TCSWPractica01.class.getName()).log(Level.INFO, " no se Guardo");

            
    }
}
