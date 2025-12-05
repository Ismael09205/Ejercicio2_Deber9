import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class AutenticacionBiometrica implements Autenticable, Auditable {

    private String usuario = "maria.lopez";
    private String huella = "huella123";
    private String facial = "rostroOK";

    private List<String> historial = new ArrayList<>();

    @Override
    public boolean autenticar(String user, String credencial) {
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        boolean okHuella = credencial.equals(huella);
        boolean okFace = credencial.equals(facial);

        if (user.equals(usuario) && (okHuella || okFace)) {
            historial.add("[EXITOSO BIOMETRICO] " + usuario + " - " + ahora.format(f));
            return true;
        } else {
            historial.add("[FALLIDO BIOMETRICO] " + usuario + " - " + ahora.format(f));
            return false;
        }
    }

    @Override public void cerrarSesion() {}
    @Override public boolean sesionActiva() { return false; }

    @Override
    public void registrarIntento(String usuario, boolean exitoso) {}

    @Override
    public List<String> obtenerHistorial(String usuario) { return historial; }
}
