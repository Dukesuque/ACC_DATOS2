package models;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "detalles")
public class Detalle {

    @EmbeddedId
    private DetalleId id;

    @ManyToOne
    @MapsId("pedidoId")
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @ManyToOne
    @MapsId("productoId")
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @Column(name = "precio_unidad")
    private BigDecimal precioUnidad;

    private Short cantidad;
    private Double descuento;

    public DetalleId getId() {
        return id;
    }

    public void setId(DetalleId id) {
        this.id = id;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public BigDecimal getPrecioUnidad() {
        return precioUnidad;
    }

    public void setPrecioUnidad(BigDecimal precioUnidad) {
        this.precioUnidad = precioUnidad;
    }

    public Short getCantidad() {
        return cantidad;
    }

    public Double getDescuento() {
        return descuento;
    }

    public void setDescuento(Double descuento) {
        this.descuento = descuento;
    }

    public void setCantidad(Short cantidad) {
        this.cantidad = cantidad;
    }
}
