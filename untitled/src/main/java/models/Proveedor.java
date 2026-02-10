package models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "proveedores")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String empresa;
    private String contacto;

    @Column(name = "cargo_contacto")
    private String cargoContacto;

    private String direccion;
    private String ciudad;
    private String region;
    private String cp;
    private String pais;
    private String telefono;
    private String fax;
    private String web;

    @OneToMany(mappedBy = "proveedor")
    private List<Producto> productos;
}