package Modelo;

import java.io.ObjectInputStream.GetField;

import javax.sql.rowset.JoinRowSet;

public class Medico {

	// Atributos
	private int nColegiado, edad, aniosExp;
	private String nombreyapellidos, especialidad;
	private CentroTrabajo centroTrabajo;
	private boolean activo;

	// Constructor por parámetros
	public Medico(int nColegiado, int edad, int aniosExp, String nombreyapellidos, String especialidad,
			CentroTrabajo centroTrabajo, boolean activo) {
		super();
		this.nColegiado = nColegiado;
		this.edad = edad;
		this.aniosExp = aniosExp;
		this.nombreyapellidos = nombreyapellidos;
		this.especialidad = especialidad;
		this.centroTrabajo = centroTrabajo;
		this.activo = activo;
	}

	// Getters y Setters
	public int getnColegiado() {
		return nColegiado;
	}

	public void setnColegiado(int nColegiado) {
		this.nColegiado = nColegiado;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getAniosExp() {
		return aniosExp;
	}

	public void setAniosExp(int aniosExp) {
		this.aniosExp = aniosExp;
	}

	public String getNombreyapellidos() {
		return nombreyapellidos;
	}

	public void setNombreyapellidos(String nombreyapellidos) {
		this.nombreyapellidos = nombreyapellidos;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public CentroTrabajo getCentroTrabajo() {
		return centroTrabajo;
	}

	public void setCentroTrabajo(CentroTrabajo centroTrabajo) {
		this.centroTrabajo = centroTrabajo;
	}

	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}

//    To String

	@Override
	public String toString() {
		return "Medico [nColegiado=" + nColegiado + ", edad=" + edad + ", aniosExp=" + aniosExp + ", nombreyapellidos="
				+ nombreyapellidos + ", especialidad=" + especialidad + ", centroTrabajo=" + centroTrabajo + ", activo="
				+ activo + ", calculoSueldo()=" + calculoSueldo() + "]";
	}

	// Método cálculo sueldo (usando atributos de la clase)
	public double calculoSueldo() {
		double sueldoBase = 1600;
		double bonus = 200;

		double sueldo = 0;

		if ((this.especialidad.equalsIgnoreCase("neurocirujano")
				|| this.especialidad.equalsIgnoreCase("investigador"))) {
			sueldo = sueldoBase + (50 * this.aniosExp) + bonus;
			return sueldo;
		} else {
			sueldo = sueldoBase + (50 * this.aniosExp);
		}	return sueldo;

	}

//   Metodo jubilacion

	public boolean jubilacion() {

		if (edad > 65 || (edad > 60 && aniosExp > 33)) {
			activo = false;
			centroTrabajo = null;
			return true;
		}
		return false;

	}

//  Metodo jubilacion2
	public boolean jubilacion2(int edad, int aniosTrab) {

		if (this.edad >= edad || (this.edad >= edad && this.aniosExp >= aniosTrab)) {
			activo = false;
			centroTrabajo = null;
			return true;
		}
		return false;
	}

	// Metodo cambio centro trabajo
	public String cambioCentroTrabajo( CentroTrabajo nuevoCentroTrabajo) {
	    if (this.isActivo()) {
	        this.centroTrabajo = nuevoCentroTrabajo;
	        return "Cambio efectuado correctamente";
	    }
	    return "No se puede cambiar de centro de trabajo a un medico jubilado";
	}

}
