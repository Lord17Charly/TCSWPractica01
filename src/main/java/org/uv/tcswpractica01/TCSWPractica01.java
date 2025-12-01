
package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *º
 * @author leo
 */
public class TCSWPractica01 {

    public static void main(String[] args) {
        ConexionDB con = ConexionDB.getInstance();
        String sql = "insert into empleados (clave,nombre,direccion,telefono ) values"
                + "('41','Gabriel', 'Av. 333', '777')";
        boolean res=con.exectute(sql);
        if(res)
            Logger.getLogger(TCSWPractica01.class.getName()).log(Level.INFO, "SE GUARDO");
        else
            Logger.getLogger(TCSWPractica01.class.getName()).log(Level.INFO, " no SE GUARDO");

            
    }
}
