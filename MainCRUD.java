package com.centroinvestigacion.vista;

import com.centroinvestigacion.conexion.JPAUtil;
import com.centroinvestigacion.controlador.ProyectoController;
import com.centroinvestigacion.modelo.Proyecto;
import java.util.List;
import java.util.Scanner;

public class MainCRUD {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProyectoController controller = new ProyectoController();
        int opcion;

        do {
            System.out.println("\n=== GESTIÓN DE PROYECTOS - CENTRO DE INVESTIGACIÓN (JPA) ===");
            System.out.println("1. Crear proyecto");
            System.out.println("2. Listar proyectos");
            System.out.println("3. Actualizar proyecto");
            System.out.println("4. Eliminar proyecto");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Líder: ");
                    String lider = sc.nextLine();
                    System.out.print("Presupuesto: ");
                    double presupuesto = Double.parseDouble(sc.nextLine());
                    System.out.print("Estado (Activo / En revisión / Finalizado): ");
                    String estado = sc.nextLine();

                    Proyecto nuevo = new Proyecto(titulo, lider, presupuesto, estado);
                    if (controller.crearProyecto(nuevo)) {
                        System.out.println("Proyecto registrado correctamente.");
                    }
                    break;

                case 2:
                    List<Proyecto> lista = controller.listarProyectos();
                    if (lista.isEmpty()) {
                        System.out.println("No hay proyectos registrados.");
                    } else {
                        for (Proyecto p : lista) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 3:
                    System.out.print("ID del proyecto a actualizar: ");
                    int idAct = Integer.parseInt(sc.nextLine());
                    Proyecto existente = controller.buscarPorId(idAct);
                    if (existente == null) {
                        System.out.println("No se encontró el proyecto con ID " + idAct);
                    } else {
                        System.out.print("Nuevo título (" + existente.getTitulo() + "): ");
                        String nTitulo = sc.nextLine();
                        System.out.print("Nuevo líder (" + existente.getLider() + "): ");
                        String nLider = sc.nextLine();
                        System.out.print("Nuevo presupuesto (" + existente.getPresupuesto() + "): ");
                        double nPresupuesto = Double.parseDouble(sc.nextLine());
                        System.out.print("Nuevo estado (" + existente.getEstado() + "): ");
                        String nEstado = sc.nextLine();

                        existente.setTitulo(nTitulo);
                        existente.setLider(nLider);
                        existente.setPresupuesto(nPresupuesto);
                        existente.setEstado(nEstado);

                        if (controller.actualizarProyecto(existente)) {
                            System.out.println("Proyecto actualizado correctamente.");
                        }
                    }
                    break;

                case 4:
                    System.out.print("ID del proyecto a eliminar: ");
                    int idDel = Integer.parseInt(sc.nextLine());
                    if (controller.eliminarProyecto(idDel)) {
                        System.out.println("Proyecto eliminado correctamente.");
                    } else {
                        System.out.println("No se pudo eliminar o no existe el ID.");
                    }
                    break;

                case 5:
                    JPAUtil.close();
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 5);

        sc.close();
    }
}