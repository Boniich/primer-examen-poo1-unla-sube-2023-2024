package test;

import java.time.LocalDate;

import modelo.Sistema;


//Parcial 2024
//Realizado 13-10-2025
//Tiempo utilizado: 1:00
//Dificultades: 
//Nota estimada: 10


public class Test {

	public static void main(String[] args) {
		
		Sistema s = new Sistema();

		try {
			System.out.println("Test 1");
			s.agregarUsuario(11111111, "Marcos", "Marolio");
			s.agregarUsuario(22222222, "Maria", "Haz");
			System.out.println(s.getUsuarios());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		try {
			System.out.println("Test 2");
			s.agregarTarjeta("111222", s.traerUsuario(11111111));
			s.agregarTarjeta("333444", s.traerUsuario(22222222));
			System.out.println(s.getTarjetas());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("Test 3");
		s.traerTarjeta("111222").agregarCarga(LocalDate.of(2024, 9, 23), 200.0);
		s.traerTarjeta("111222").agregarCarga(LocalDate.of(2024, 9, 30), 800.0);
		System.out.println(s.traerTarjeta("111222").getCargas());
		System.out.println("Saldo actual: "+s.traerTarjeta("111222").getSaldoActual());
		
		try {
			System.out.println("Test 4");
			s.traerTarjeta("111222").agregarViaje("Colectivo 1", 100.0, LocalDate.of(2024, 10, 1));
			s.traerTarjeta("111222").agregarViaje("Colectivo 1", 100.0, LocalDate.of(2024, 10, 2));
			s.traerTarjeta("111222").agregarViaje("Colectivo 2", 200.0, LocalDate.of(2024, 10, 2));
			s.traerTarjeta("111222").agregarViaje("Colectivo 3", 100.0, LocalDate.of(2024, 10, 2));
			s.traerTarjeta("111222").agregarViaje("Colectivo 4", 150.0, LocalDate.of(2024, 10, 2));
			s.traerTarjeta("111222").agregarViaje("Colectivo 1", 100.0, LocalDate.of(2024, 10, 3));
			s.traerTarjeta("111222").agregarViaje("Colectivo 1", 100.0, LocalDate.of(2024, 10, 4));
			System.out.println(s.traerTarjeta("111222").getViajes());
			System.out.println("Saldo actual: "+s.traerTarjeta("111222").getSaldoActual());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		
		try {
			System.out.println("Test 5");
			s.traerTarjeta("111222").agregarViaje("Colectivo 1", 1000.0, LocalDate.of(2024, 10, 2));
			System.out.println(s.traerTarjeta("111222").getViajes());
			System.out.println("Saldo actual: "+s.traerTarjeta("111222").getSaldoActual());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("Test 6");
		System.out.println(s.traerTarjeta("111222").calcularGastoTarjetaEnDia(LocalDate.of(2024, 10, 2)));
		
		System.out.println("Test 7");
		System.out.println(s.traerUsuariosSinDaldo());
		
		
		try {
			System.out.println("Test 8");
			s.agregarUsuario(22222222, "Maria", "Haz");
			System.out.println(s.getUsuarios());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		try {
			System.out.println("Test 9");
			s.agregarTarjeta("123", s.traerUsuario(22222222));
			System.out.println(s.getTarjetas());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
