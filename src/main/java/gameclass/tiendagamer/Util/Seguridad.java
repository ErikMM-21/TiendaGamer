
package gameclass.tiendagamer.Util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Seguridad {
    public static String MD5(String txt){
    StringBuilder sb=new StringBuilder();
        try{
            MessageDigest md=MessageDigest.getInstance("MD5");
            //StandardCharsets.UTF_8 es para que los caracteres especiales 'ñ' sean legibles para todos los sistemas operativos
            byte[] txtbytes=md.digest(txt.getBytes(StandardCharsets.UTF_8));
                for(byte e:txtbytes){
                    sb.append(String.format("%02x", e));
                }   
        }catch(NoSuchAlgorithmException e){
        System.out.print(e);
        }
    return sb.toString();
    }
}
