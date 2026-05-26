package sistema_alumnos.model;

import lombok.Data;
// Importamos las herramientas correctas de MongoDB:
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data // Esto te ahorra escribir los getters y setters a mano si usas Lombok
@Document(collection = "alumnos")
public class Alumno {
    
    @Id
    private String id;
    private String nombre;
}