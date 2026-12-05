package com.centroinvestigacion.controlador;

import com.centroinvestigacion.conexion.JPAUtil;
import com.centroinvestigacion.modelo.Proyecto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class ProyectoController {

    public boolean crearProyecto(Proyecto p) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(p);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.err.println("Error al crear proyecto: " + e.getMessage());
            return false;
        } finally {
            em.close();
        }
    }

    public Proyecto buscarPorId(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Proyecto.class, id);
        } finally {
            em.close();
        }
    }

    public List<Proyecto> listarProyectos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT p FROM Proyecto p ORDER BY p.id", Proyecto.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public boolean actualizarProyecto(Proyecto p) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(p);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.err.println("Error al actualizar proyecto: " + e.getMessage());
            return false;
        } finally {
            em.close();
        }
    }

    public boolean eliminarProyecto(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Proyecto p = em.find(Proyecto.class, id);
            if (p != null) {
                em.remove(p);
                tx.commit();
                return true;
            }
            tx.rollback();
            return false;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.err.println("Error al eliminar proyecto: " + e.getMessage());
            return false;
        } finally {
            em.close();
        }
    }
}