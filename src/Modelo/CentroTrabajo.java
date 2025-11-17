package Modelo;

import java.util.Objects;

public class CentroTrabajo {

//	Atributos
	
	private String nombreCentroTrabajo,direccion;
	private int nEmpleados;
	
	
	
//	Metodos
//	por parámetros
	public CentroTrabajo(String nombreCentroTrabajo, String direccion, int nEmpleados) {
		super();
		this.nombreCentroTrabajo = nombreCentroTrabajo;
		this.direccion = direccion;
		this.nEmpleados = nEmpleados;
	}
//	por defecto
	public CentroTrabajo() {
		
	}
	
//	Gettrs ysetters
	
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	
	
//	equals
	@Override
	public int hashCode() {
		return Objects.hash(direccion, nEmpleados, nombreCentroTrabajo);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CentroTrabajo other = (CentroTrabajo) obj;
		return Objects.equals(direccion, other.direccion) && nEmpleados == other.nEmpleados
				&& Objects.equals(nombreCentroTrabajo, other.nombreCentroTrabajo);
	}
	
	
//	To String
	@Override
	public String toString() {
		return "CentroTrabajo [nombreCentroTrabajo=" + nombreCentroTrabajo + ", direccion=" + direccion
				+ ", nEmpleados=" + nEmpleados + "]";
	}
	
	
	

	
	
	
	
	
	
	
	
	
	
	

	
	
	
}
