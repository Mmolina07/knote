package io.learnk8s.knote;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "notes")
public class Note {

    @Id
    private String id;
    private String description;

    // ✅ Constructor vacío (necesario para que Spring Data pueda instanciar la clase)
    public Note() {}

    // ✅ Constructor con parámetros (usado en el controlador)
    public Note(String id, String description) {
        this.id = id;
        this.description = description;
    }

    // ✅ Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // ✅ Método toString (útil para depuración y vistas)
    @Override
    public String toString() {
        return description;
    }
}