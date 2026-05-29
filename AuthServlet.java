import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// LINEAMIENTO: Mapeo del servlet para el servicio web de autenticación
@WebServlet("/AuthServlet")
public class AuthServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AuthServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Configuración de las respuestas en formato JSON y codificación UTF-8
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            // Captura de credenciales enviadas por el usuario
            String usuario = request.getParameter("usuario");
            String contrasena = request.getParameter("contrasena");

            // VALIDACIÓN: Verificar que los campos no estén vacíos
            if (usuario != null && contrasena != null) {
                
                // Validación simulada para la evidencia
                boolean isAuthenticated = usuario.equals("admin") && contrasena.equals("12345");

                if (isAuthenticated) {
                    // LINEAMIENTO: Mensaje de autenticación satisfactoria
                    response.setStatus(HttpServletResponse.SC_OK); // Código HTTP 200 (OK)
                    out.print("{\"status\": \"success\", \"message\": \"Autenticación satisfactoria\"}");
                } else {
                    // LINEAMIENTO: Devolver error en la autenticación en caso contrario
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // Código HTTP 401
                    out.print("{\"status\": \"error\", \"message\": \"Error en la autenticación\"}");
                }
                
            } else {
                // CASO C: Enrutamiento o petición inválida (Faltan parámetros)
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // Código HTTP 400
                out.print("{\"status\": \"error\", \"message\": \"Faltan parámetros requeridos (usuario y contraseña)\"}");
            }

        } catch (Exception e) {
            // Manejo de excepciones del servidor o errores de conexión de base de datos
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // Código HTTP 500
            out.print("{\"status\": \"error\", \"message\": \"Error de conexión en el servidor: " + e.getMessage() + "\"}");
        } finally {
            if (out != null) {
                out.flush();
                out.close();
            }
        }
    }
}