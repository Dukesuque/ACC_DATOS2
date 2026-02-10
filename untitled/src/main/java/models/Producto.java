package models;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;


@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String producto;

    @ManyToOne
    @JoinColumn(name = "proveedor_id")
    private Proveedor proveedor;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @Column(name = "cantidad_por_unidad")
    private String cantidadUnidad;

    @Column(name = "precio_unidad")
    private BigDecimal precioUnidad;

    @Column(name = "unidades_existencia")
    private Short unidadesExistencia;

    @Column(name = "unidades_pedido")
    private Short unidadesPedido;

    @Column(name = "nivel_nuevo_pedido")
    private Integer nivelNuevoPedido;

    @OneToMany(mappedBy = "producto")
    private List<Detalle> detalles;

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public BigDecimal getPrecioUnidad() {
        return precioUnidad;
    }

    public void setPrecioUnidad(BigDecimal precioUnidad) {
        this.precioUnidad = precioUnidad;
    }

    public String getCantidadUnidad() {
        return cantidadUnidad;
    }

    public void setCantidadUnidad(String cantidadUnidad) {
        this.cantidadUnidad = cantidadUnidad;
    }

    public Short getUnidadesExistencia() {
        return unidadesExistencia;
    }

    public void setUnidadesExistencia(Short unidadesExistencia) {
        this.unidadesExistencia = unidadesExistencia;
    }


    public Short getUnidadesPedido() {
        return unidadesPedido;
    }

    public void setUnidadesPedido(Short unidadesPedido) {
        this.unidadesPedido = unidadesPedido;
    }

    public Integer getNivelNuevoPedido() {
        return nivelNuevoPedido;
    }

    public void setNivelNuevoPedido(Integer nivelNuevoPedido) {
        this.nivelNuevoPedido = nivelNuevoPedido;
    }

    public List<Detalle> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<Detalle> detalles) {
        this.detalles = detalles;
    }
}
