package Principal;

import java.util.Scanner;
import java.util.Set;

import Modelo.CentroTrabajo;
import Modelo.Medico;


public class PrincipalMedicos {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
//Creacion evitando meter todos los datos.
		CentroTrabajo hospital1= new CentroTrabajo( "Oviedo","c/Uria",1500);
		CentroTrabajo hospital2= new CentroTrabajo( "Mieres","c/Asturias",500);	
		Medico medico1 = new Medico(123, 35, 5, "luis", "investigador",hospital1, true);
		Medico medico2 = new Medico(456, 60, 35, "ana", "general", hospital2, true);
		
//		Creación por parámetros medico 1
//		System.out.println("Medico 1");
//		System.out.println("---------");
//		System.out.println("Indica numero colegiado");
//		int nColegiado=teclado.nextInt();
//		System.out.println("Indica edad");
//		int edad=teclado.nextInt();
//		System.out.println("Indica años de experiencia");
//		int aniosExp=teclado.nextInt();
//		System.out.println("Indica nombre y apellidos");
//		teclado.nextLine();
//		String nombreyapellidos=teclado.nextLine();
//		System.out.println("Indica especialidad");
//		String especialidad=teclado.nextLine();
//		System.out.println("Indica centro de trabajo");
//		String centroTrabajo=teclado.nextLine();
//		System.out.println("Indica si esta activo:true/false");
//		boolean activo=teclado.nextBoolean();

//		Medico medico1=new Medico(nColegiado,edad,aniosExp,nombreyapellidos,especialidad,centroTrabajo,activo);
//		System.out.println(medico1.toString());

//Creación por parámetros medico 2

//		Medico medico2= new Medico();
//		System.out.println("Medico 2");
//		System.out.println("---------");
//		System.out.println("Indica numero colegiado");
//		nColegiado=teclado.nextInt();
//		medico2.setnColegiado(nColegiado);
//		System.out.println("Indica edad");
//		edad=teclado.nextInt();
//		medico2.setEdad(edad);
//		System.out.println("Indica años de experiencia");
//		aniosExp=teclado.nextInt();
//		medico2.setAniosExp(aniosExp);
//		System.out.println("Indica nombre y apellidos");
//		teclado.nextLine();
//		nombreyapellidos=teclado.nextLine();
//		medico2.setNombreyapellidos(nombreyapellidos);
//		System.out.println("Indica especialidad");
//		especialidad=teclado.nextLine();
//		medico2.setEspecialidad(especialidad);
//		System.out.println("Indica centro de trabajo");
//		centroTrabajo=teclado.nextLine();
//		medico2.setCentroTrabajo(centroTrabajo);
//		System.out.println("Indica si esta activo:true/false");
//		activo=teclado.nextBoolean();
//		medico2.setActivo(activo);
//		
//		System.out.println(medico2.toString());

		int selector;
		do {
			System.out.println("Menu de opciones");
			System.out.println("-----------------");
			System.out.println("1- Mostrar datos de los médicos");
			System.out.println("2- Mostrar sueldos");
			System.out.println("3- Jubilar médicos");
			System.out.println("4- Cambiar el centro de trabajo");
			System.out.println("5- Salir");
			selector = teclado.nextInt();

			switch (selector) {
			case 1:
				System.out.println("Medico 1:" + medico1.toString());
				System.out.println("---------------------------");
				System.out.println("Medico 2:" + medico2.toString());

				break;

			case 2:
				int medico;
				do {
					System.out.println("Indica de qué medico deseas conocer el sueldo:");
					medico = teclado.nextInt();
					if (medico == 1) {
						System.out.println("El sueldo del medico 1 es :" + medico1.calculoSueldo());
					} else if (medico == 2) {
						System.out.println("El sueldo del medico 2 es :" + medico1.calculoSueldo());
					} else {
						System.out.println("Error indica un medico correcto");
					}
				} while (medico != 1 && medico != 2);

				break;

			case 3:
				System.out.println("Jubilar a los medicos");
				System.out.println("¿Han cambiado las condiciones de jubilación? true/false");
				boolean resp = teclado.nextBoolean();
				if (resp == true) {
					System.out.println("Indica la nueva edad para jubilarse");
					int edad = teclado.nextInt();
					System.out.println("Indica los nuevos años trabajados");
					int aniosTrab = teclado.nextInt();
					System.out.println("El medico 1 se puede jubilar:" + medico1.jubilacion2(edad, aniosTrab));
					System.out.println("El medico 2 se puede jubilar:" + medico2.jubilacion2(edad, aniosTrab));
				} else {
					System.out.println("El medico 1 se puede jubilar:" + medico1.jubilacion());
					System.out.println("El medico 1 se puede jubilar:" + medico2.jubilacion());
				}

				break;

			case 4:

				int medicoCambio;
				do {
					System.out.println("¿De qué médico desea cambiar el centro de trabajo?");
					medicoCambio = teclado.nextInt();
					teclado.nextLine(); // limpiar buffer
					System.out.println("Indique nuevo centro de trabajo");
					String nuevoCentroTrabajo = teclado.nextLine();
					System.out.println("Indique dirección centro de trabajo");
					String dirCentroTrabajo = teclado.nextLine();
					System.out.println("Indique empleados centro de trabajo");
					int emplCentroTrabajo = teclado.nextInt();
					CentroTrabajo nuevoTrabajo= new CentroTrabajo(nuevoCentroTrabajo,dirCentroTrabajo,emplCentroTrabajo);

				       if (medicoCambio == 1) {
				            System.out.println(medico1.cambioCentroTrabajo(nuevoTrabajo));
				        } else if (medicoCambio == 2) {
				            System.out.println(medico2.cambioCentroTrabajo(nuevoTrabajo));
				        } else {
				            System.out.println("Error: escoja un médico correcto");
				        }
				} while (medicoCambio != 1 && medicoCambio != 2);

				break;

			case 5:

				System.out.println("Fin del programa");

				break;

			default:
				break;
			}
		} while (selector != 5);
		
		
//		Preguntas para razonar
//		Supón que siempre que se crea un médico se va a hacer con su constructor con parámetros (se eliminaría su constructor por defecto). ¿Qué métodos set eliminarías?
//		setNumColegiado
//		setNombre
//		setApellidos
//		setEdad
//		setEspecialidad
//		setAniosExperiencia
//		setCentroTrabajo
//		setActivo
//		
//		Se eliminarian las que no se van a cambiar, es decir:
//		setNumColegiado
//		setNombre
//		setApellidos
		

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		teclado.close();
	}
}
