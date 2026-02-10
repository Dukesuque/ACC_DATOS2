package MainApp;

import models.*;
import utils.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class main {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();



        //.- Mostrar el nombre del producto y el nombre de la categoría de todos
        // los productos que contengan la letra Q en el nombre.
        List<Object[]> resultados = session
                .createQuery("""
        SELECT p.categoria.categoria, p.producto
        FROM Producto p
        WHERE LOWER(p.producto) LIKE '%q%'
        ORDER BY p.categoria.categoria, p.producto
    """, Object[].class)
                .getResultList();

        for (Object[] fila : resultados) {
            System.out.println("Categoria: " + fila[0] + " | Producto: " + fila[1]);
        }


        List<Object[]> resultados2 = session.createQuery("""
                Select p.categoria, p.producto
                from producto p
                Where Lower(p.producto) Like '%q%'
                order by p.categoria.categoria, p.producto
                """, Object[].class).getResultList();

    for (Object[] fila : resultados) {
        System.out.println("Categoria: " + fila[0] + " Producto: " + fila[1]);
    }




        session.close();
    }
}
