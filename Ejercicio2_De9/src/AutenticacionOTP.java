import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AutenticacionOTP implements Autenticable, MultiFactor, Auditable {

    private String usuario = "juan.gonzalez";
    private String password = "secure456";
    private String codigoOTP;
    private int intentos = 3;

    private List<String> historial = new ArrayList<>();

    @Override
    public boolean autenticar(String user, String cred) {
        return user.equals(usuario) && cred.equals(password);
    }

    @Override
    public String generarCodigoVerificacion() {
        Random r = new Random();
        codigoOTP = String.format("%06d", r.nextInt(1_000_000));
        return codigoOTP;
    }

    @Override
    public boolean verificarCodigo(String codigo) {
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        if (codigo.equals(codigoOTP)) {
            historial.add("[EXITOSO OTP] " + usuario + " - " + ahora.format(f));
            return true;
        } else {
            intentos--;
            historial.add("[FALLIDO OTP] " + usuario + " - " + ahora.format(f));
            return false;
        }
    }

    @Override public int intentosRestantes() { return intentos; }
    @Override public void cerrarSesion() {}
    @Override public boolean sesionActiva() { return false; }

    @Override
    public void registrarIntento(String usuario, boolean exitoso) {}

    @Override
    public List<String> obtenerHistorial(String usuario) { return historial; }
}
