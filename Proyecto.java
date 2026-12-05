package com.centroinvestigacion.modelo;

	import jakarta.persistence.*;

	@Entity
	@Table(name = "proyectos")
	public class Proyecto {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id")
	    private int id;

	    @Column(name = "titulo", nullable = false, length = 150)
	    private String titulo;

	    @Column(name = "lider", nullable = false, length = 100)
	    private String lider;

	    @Column(name = "presupuesto", nullable = false)
	    private double presupuesto;

	    @Column(name = "estado", nullable = false, length = 50)
	    private String estado;

	    public Proyecto() {
	    }

	    public Proyecto(String titulo, String lider, double presupuesto, String estado) {
	        this.titulo = titulo;
	        this.lider = lider;
	        this.presupuesto = presupuesto;
	        this.estado = estado;
	    }

	    public int getId() { return id; }
	    public void setId(int id) { this.id = id; }

	    public String getTitulo() { return titulo; }
	    public void setTitulo(String titulo) { this.titulo = titulo; }

	    public String getLider() { return lider; }
	    public void setLider(String lider) { this.lider = lider; }

	    public double getPresupuesto() { return presupuesto; }
	    public void setPresupuesto(double presupuesto) { this.presupuesto = presupuesto; }

	    public String getEstado() { return estado; }
	    public void setEstado(String estado) { this.estado = estado; }

	    @Override
	    public String toString() {
	        return "Proyecto [id=" + id + ", titulo=" + titulo + ", lider=" + lider
	                + ", presupuesto=" + presupuesto + ", estado=" + estado + "]";
	    }
	}


