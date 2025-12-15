package com.com.example.AppSemana2Backend.controller; // ⬅️ Asegúrate de que este paquete sea correcto

import com.com.example.AppSemana2Backend.model.Registro;
import com.com.example.AppSemana2Backend.repository.RegistroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/registros") // Mapea todas las peticiones a la ruta base /registros
public class RegistroController {

    // Inyección de Dependencia del Repositorio. Spring se encarga de crear la instancia.
    @Autowired
    private RegistroRepository registroRepository;

    /**
     * Endpoint 1: GET /registros
     * Usado por la aplicación Android (RegistroApiService) para sincronizar todos los datos.
     * Retorna: Una lista de todos los objetos Registro en la base de datos.
     */
    @GetMapping
    public List<Registro> getAllRegistros() {
        return registroRepository.findAll();
    }

    /**
     * Endpoint 2: POST /registros
     * Usado por la aplicación Android para enviar un nuevo registro (compra de entrada) al servidor.
     * Recibe: Un objeto Registro en formato JSON en el cuerpo de la petición.
     * Retorna: El objeto Registro guardado con el nuevo ID y fecha de registro.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Registro createRegistro(@RequestBody Registro registro) {

        // Forzar que siempre se cree un nuevo registro (insert)
        registro.setId(null);

        if (registro.getFechaRegistro() == null || registro.getFechaRegistro() == 0) {
            registro.setFechaRegistro(System.currentTimeMillis());
        }

        return registroRepository.save(registro);
    }

}