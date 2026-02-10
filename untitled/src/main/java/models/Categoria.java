package models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String categoria;
    private String descripcion;

    @OneToMany(mappedBy = "categoria")
    private List<Producto> productos;
}