import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA DE AUTENTICACIÓN ===");

        //basica
        System.out.println("\n--- Autenticación Básica ---");
        AutenticacionBasica basica = new AutenticacionBasica();

        System.out.print("Usuario: ");
        String u1 = sc.nextLine();
        System.out.print("Password: ");
        String p1 = sc.nextLine();

        if (basica.autenticar(u1, p1))
            System.out.println("✓ Autenticación exitosa");
        else
            System.out.println("✗ Autenticación fallida");

        // OTP
        System.out.println("\n--- Autenticación OTP ---");
        AutenticacionOTP otp = new AutenticacionOTP();

        System.out.print("Usuario: ");
        String u2 = sc.nextLine();
        System.out.print("Password: ");
        String p2 = sc.nextLine();

        if (otp.autenticar(u2, p2)) {
            String code = otp.generarCodigoVerificacion();
            System.out.println("Código OTP generado: " + code);

            while (otp.intentosRestantes() > 0) {
                System.out.print("Ingrese OTP: ");
                String ing = sc.nextLine();

                if (otp.verificarCodigo(ing)) {
                    System.out.println("✓ OTP correcto");
                    break;
                } else {
                    System.out.println("✗ Incorrecto - Restantes: " + otp.intentosRestantes());
                }
            }
        } else {
            System.out.println("Credenciales incorrectas.");
        }

        // Biometrica
        System.out.println("\n--- Autenticación Biométrica ---");
        AutenticacionBiometrica bio = new AutenticacionBiometrica();

        System.out.print("Usuario: ");
        String ub = sc.nextLine();
        System.out.print("Dato biométrico: ");
        String cb = sc.nextLine();

        if (bio.autenticar(ub, cb))
            System.out.println("✓ Autenticación biométrica exitosa");
        else
            System.out.println("✗ Fallo biométrico");

        //Historial
        System.out.println("\n--- HISTORIAL BÁSICO ---");
        basica.obtenerHistorial(u1).forEach(System.out::println);

        System.out.println("\n--- HISTORIAL OTP ---");
        otp.obtenerHistorial(u2).forEach(System.out::println);

        System.out.println("\n--- HISTORIAL BIOMÉTRICO ---");
        bio.obtenerHistorial(ub).forEach(System.out::println);

        sc.close();
    }
}
