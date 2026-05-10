package cl.duoc.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "mascotas")
public class Mascota {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nombre;
    
    @Column(nullable = false)
    private String especie;
    
    private String raza;
    
    private Integer edad;
    
    private String genero;
    
    private String ubicacion;
    
    private String foto;
    
    @Column(nullable = false)
    private Boolean disponible = true;
    
    private String descripcion;
    
    // Constructores
    public Mascota() {}
    
    public Mascota(String nombre, String especie, String raza, Integer edad, 
                   String genero, String ubicacion, String foto, String descripcion) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.genero = genero;
        this.ubicacion = ubicacion;
        this.foto = foto;
        this.descripcion = descripcion;
        this.disponible = true;
    }
    
    // Getters y Setters
    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public String getNombre() { 
        return nombre; 
    }
    
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    
    public String getEspecie() { 
        return especie; 
    }
    
    public void setEspecie(String especie) { 
        this.especie = especie; 
    }
    
    public String getRaza() { 
        return raza; 
    }
    
    public void setRaza(String raza) { 
        this.raza = raza; 
    }
    
    public Integer getEdad() { 
        return edad; 
    }
    
    public void setEdad(Integer edad) { 
        this.edad = edad; 
    }
    
    public String getGenero() { 
        return genero; 
    }
    
    public void setGenero(String genero) { 
        this.genero = genero; 
    }
    
    public String getUbicacion() { 
        return ubicacion; 
    }
    
    public void setUbicacion(String ubicacion) { 
        this.ubicacion = ubicacion; 
    }
    
    public String getFoto() { 
        return foto; 
    }
    
    public void setFoto(String foto) { 
        this.foto = foto; 
    }
    
    public Boolean getDisponible() { 
        return disponible; 
    }
    
    public void setDisponible(Boolean disponible) { 
        this.disponible = disponible; 
    }
    
    public String getDescripcion() { 
        return descripcion; 
    }
    
    public void setDescripcion(String descripcion) { 
        this.descripcion = descripcion; 
    }
    
    // Método toString()
    @Override
    public String toString() {
        return "Mascota{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", raza='" + raza + '\'' +
                ", edad=" + edad +
                ", genero='" + genero + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                ", disponible=" + disponible +
                '}';
    }
    
    // Método equals() y hashCode() basados en id
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Mascota mascota = (Mascota) o;
        return id != null && id.equals(mascota.id);
    }
    
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}