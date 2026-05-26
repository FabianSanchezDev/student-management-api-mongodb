package sistema_alumnos.repository; // Quitamos el com.proyecto porque tu carpeta se llama sistema_alumnos

import sistema_alumnos.model.Alumno; // Ajustamos esto también
import org.springframework.data.mongodb.repository.MongoRepository; 
import org.springframework.stereotype.Repository;
    
@Repository
public interface AlumnoRepository extends MongoRepository<Alumno, String> {
}