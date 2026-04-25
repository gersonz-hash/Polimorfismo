package main;

import ejercicio1.*;
import ejercicio2.*;
import ejercicio3.*;
import ejercicio4.*;
import ejercicio5.*;
import ejercicio6.*;
import ejercicio7.*;
import ejercicio8.*;
import ejercicio9.*;
import ejercicio10.*;
public class Main {
	
	
	
	//Polimorfismo es cuando un mismo método se comporta diferente según el objeto que lo use.
	//Herencia es cuando una clase (hija) obtiene atributos y métodos de otra clase (padre).
	//this es referirse al objeto actual para usar sus propios atributos y métodos.
	//te permite usar lo que ya tiene la clase padre desde la hija.
	

	public static void main(String[] args) {
		System.out.println("*******Ejercicio 1: Animal Y Perro***********");
		ejecutarEje1();
		
		System.out.println("\n***********Ejercicio 2: Figura y Rectangulo************");
		ejecutarEje2();
		
		System.out.println("\n***********Ejercicio 3: Empleado y Vendedor************");
		ejecutarEje3();
		
		System.out.println("\n***********Ejercicio 4: Cuenta y CuentaAhorro************");
		ejecutarEje4();
		
		System.out.println("\n*************Ejercicio 5: Transporte y Avion**************");
		ejecutarEje5();
		
		System.out.println("\n*************Ejercicio 6: Persona y Estudiante**************");
		ejecutarEje6();
		
		System.out.println("\n*************Ejercicio 7: Vehículo y Motocicleta**************");
		ejecutarEje7();
		
		System.out.println("\n*************Ejercicio 8: Producto y ProductoDigital**************");
		ejecutarEje8();
		
		System.out.println("\n*************Intrumento y Guitarra**************");
		ejecutarEje9();
		
		System.out.println("\n*************Ejercicio 10: Trabajador y TrabajadorPorHora**************");
		ejecutarEje10();

	}
	public static void ejecutarEje1() {
		Animal a1=new Perro();
		
		System.out.println("----Perro-----");
		a1.hacerSonido();
	}
	public static void ejecutarEje2() {
		Figura f1=new Rectangulo();
		
		f1.setAltura(10);
		f1.setBase(40.45);
		
		System.out.println("Area del Rectangulo: "+f1.area());
	}
	public static void ejecutarEje3() {
		Empleado e1=new Vendedor("Gerson", 2000);
		
		System.out.println("------Resumen-----");
		System.out.println(e1.resumen());
	}
	public static void ejecutarEje4() {
		Cuenta c=new CuentaAhorro(50000, 2500);
		
		c.depositar(2000);
		System.out.println("El saldo de la cuenta es: "+c.getSaldo());
	}
	public static void ejecutarEje5() {
		Transporte t1=new Avion();
		
		System.out.println("-------Transporte---------");
		t1.moverse();
	}
	public static void ejecutarEje6() {
		Persona p1=new Estudiante("0905-25-1463", "Ingenieria En Sistemas");
		
		System.out.println("------------Estudiante----------");
		p1.presentarse();
		
	}
	public static void ejecutarEje7() {
		Vehículo v1=new Motocicleta();
		
		System.out.println("------Motocicleta-------");
		v1.enscender();
	}
	
	public static void ejecutarEje8() {
		Producto p=new ProductoDigital("Leche", 15, 10, "Pequeño");
		
		p.mostrarDescripcion();
	}
	
	public static void ejecutarEje9() {
		System.out.println("-------Instrumento-----");
		Instrumento i1=new Guitarra();
		
		System.out.println("Guitarra");
		i1.tocar();
	}
	
	public static void ejecutarEje10(){
		System.out.println("-------Trabajador por Hora------");
		Trabajador t1=new TrabajadorPorHora(12, 500);
		
		System.out.println("Pago total: "+t1.calcularPago());
		
	}
}
