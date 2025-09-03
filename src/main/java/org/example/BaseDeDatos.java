package org.example;

import jakarta.persistence.*;

public class BaseDeDatos {

    private EntityManagerFactory factory;
    private EntityManager manager;
    private String ruta;

    public BaseDeDatos(String ruta) {
        this.ruta = ruta;
        this.factory = Persistence.createEntityManagerFactory(this.ruta);
        this.manager = factory.createEntityManager();
    }

    boolean existeOperacion(Operacion operacion) {
        try {
            TypedQuery<Operacion> query = manager.createQuery(
                    "SELECT o FROM Operacion o WHERE o.id.operacion = :op AND o.id.valor = :val",
                    Operacion.class
            );
            query.setParameter("op", operacion.getOperacion());
            query.setParameter("val", operacion.getValor());
            query.getSingleResult();
            return true;
        } catch (NoResultException e) {
            return false;
        }
    }

    Operacion recuperarOperacion(Operacion operacion) {
        try {
            TypedQuery<Operacion> query = manager.createQuery(
                    "SELECT o FROM Operacion o WHERE o.id.operacion = :op AND o.id.valor = :val",
                    Operacion.class
            );
            query.setParameter("op", operacion.getOperacion());
            query.setParameter("val", operacion.getValor());
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    void insertarOperacion(Operacion operacion) {
        try {
            manager.getTransaction().begin();
            manager.persist(operacion);
            manager.getTransaction().commit();
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getRuta() {
        return ruta;
    }

    public EntityManager getManager() {
        return manager;
    }

    public EntityManagerFactory getFactory() {
        return factory;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public void setFactory(EntityManagerFactory factory) {
        this.factory = factory;
    }

    public void setManager(EntityManager manager) {
        this.manager = manager;
    }
}
