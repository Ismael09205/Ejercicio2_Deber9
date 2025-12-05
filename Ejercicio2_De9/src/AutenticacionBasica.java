import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class AutenticacionBasica implements Autenticable, Auditable {

    private String usuario = "admin";
    private String password = "admin123";
    private boolean sesionActiva = false;
    private int intentosFallidos = 0;
    private List<String> historial = new ArrayList<>();

    @Override
    public boolean autenticar(String user, String pass) {
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        if (intentosFallidos >= 3) {
            historial.add("[BLOQUEO] El usuario está bloqueado - " + ahora.format(f));
            System.out.println("CUENTA BLOQUEADA");
            return false;
        }

        if (user.equals(usuario) && pass.equals(password)) {
            sesionActiva = true;
            historial.add("[EXITOSO] " + user + " - " + ahora.format(f));
            return true;
        } else {
            intentosFallidos++;
            historial.add("[FALLIDO] " + user + " - " + ahora.format(f));
            return false;
        }
    }

    @Override public void cerrarSesion() { sesionActiva = false; }
    @Override public boolean sesionActiva() { return sesionActiva; }

    @Override
    public void registrarIntento(String usuario, boolean exitoso) {}

    @Override
    public List<String> obtenerHistorial(String usuario) { return historial; }

    public int getIntentosFallidos() { return intentosFallidos; }
}
