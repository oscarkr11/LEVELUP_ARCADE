package service;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordService {

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";
    private static final String PREFIJO = "pbkdf2";
    private static final int ITERACIONES = 65536;
    private static final int LONGITUD_CLAVE = 256;
    private static final int LONGITUD_SALT = 16;

    private PasswordService() {
    }

    public static String generarHash(String password) {
        byte[] salt = generarSalt();
        byte[] hash = calcularHash(password, salt, ITERACIONES);

        return PREFIJO + "$"
                + ITERACIONES + "$"
                + Base64.getEncoder().encodeToString(salt) + "$"
                + Base64.getEncoder().encodeToString(hash);
    }

    public static boolean verificarPassword(String password, String passwordGuardado) {
        if (password == null || passwordGuardado == null) {
            return false;
        }

        if (!esHashSeguro(passwordGuardado)) {
            return password.equals(passwordGuardado);
        }

        try {
            String[] partes = passwordGuardado.split("\\$");
            if (partes.length != 4) {
                return false;
            }

            int iteraciones = Integer.parseInt(partes[1]);
            byte[] salt = Base64.getDecoder().decode(partes[2]);
            byte[] hashGuardado = Base64.getDecoder().decode(partes[3]);
            byte[] hashCalculado = calcularHash(password, salt, iteraciones);

            return compararBytes(hashGuardado, hashCalculado);

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static boolean esHashSeguro(String passwordGuardado) {
        return passwordGuardado != null && passwordGuardado.startsWith(PREFIJO + "$");
    }

    private static byte[] generarSalt() {
        byte[] salt = new byte[LONGITUD_SALT];
        new SecureRandom().nextBytes(salt);
        return salt;
    }

    private static byte[] calcularHash(String password, byte[] salt, int iteraciones) {
        try {
            KeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    salt,
                    iteraciones,
                    LONGITUD_CLAVE
            );

            SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITMO);
            return factory.generateSecret(spec).getEncoded();

        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new IllegalStateException("No se pudo generar el hash de la password", e);
        }
    }

    private static boolean compararBytes(byte[] a, byte[] b) {
        if (a.length != b.length) {
            return false;
        }

        int resultado = 0;
        for (int i = 0; i < a.length; i++) {
            resultado |= a[i] ^ b[i];
        }

        return resultado == 0;
    }
}
