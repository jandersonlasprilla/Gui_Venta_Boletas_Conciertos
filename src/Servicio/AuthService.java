package Servicio;

import java.util.Arrays;


public class AuthService {

    private static final String USUARIO_VALIDO = "Operario";
    private static final char[] CLAVE_VALIDA = "Caliventas".toCharArray();

    /**
     * @return 
     */
    public boolean autenticar(String usuario, char[] clave) {
        if (usuario == null || clave == null) {
            return false;
        }
        return USUARIO_VALIDO.equals(usuario.trim()) && Arrays.equals(CLAVE_VALIDA, clave);
    }
}
