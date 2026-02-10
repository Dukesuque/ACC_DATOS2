package models;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class DetalleId implements Serializable {

    private Integer pedidoId;
    private Integer productoId;

    // constructor vacío
    public DetalleId() {}

    // constructor completo
    public DetalleId(Integer pedidoId, Integer productoId) {
        this.pedidoId = pedidoId;
        this.productoId = productoId;
    }

    // equals y hashCode (OBLIGATORIOS)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleId)) return false;
        DetalleId that = (DetalleId) o;
        return Objects.equals(pedidoId, that.pedidoId) &&
                Objects.equals(productoId, that.productoId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pedidoId, productoId);
    }
}
