package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Tarjeta {

	private String codigo;
	private Usuario usuario;
	private List<Viaje> viajes;
	private List<Carga> cargas;
	private double saldoActual;
	
	public Tarjeta(String codigo, Usuario usuario) throws Exception {
		super();
		this.setCodigo(codigo);
		this.usuario = usuario;
		this.viajes = new ArrayList<Viaje>();
		this.cargas = new ArrayList<Carga>();
		this.saldoActual = 0;
	}
	
	public boolean agregarCarga(LocalDate fecha, double valor) {
		this.setSaldoActual((this.getSaldoActual()+valor));
		return cargas.add(new Carga(fecha,valor));
	}
	
	public List<Viaje> traerViajes(LocalDate fecha){
		List<Viaje> viajesPorFecha= new ArrayList<Viaje>();
		for(Viaje v: viajes) {
			if(v.getFecha().equals(fecha)) {
				viajesPorFecha.add(v);
			}
		}
		return viajesPorFecha;
	}
	
	public void agregarViaje(String medioYLinea, double precio, LocalDate fecha) throws Exception {
		int cantidadViajes = traerViajes(fecha).size();
		double descuento = 0;
		if(cantidadViajes == 2) {
			descuento = (precio*50)/100;
		}else if(cantidadViajes == 1) {
			descuento = (precio*25)/100;
		}
		
		if((precio-descuento) > saldoActual) throw new Exception("Error: El saldo es insuficiente");
		
		viajes.add(new Viaje(medioYLinea,precio,descuento,fecha));
		
		this.setSaldoActual(this.getSaldoActual()-(precio-descuento));
	}
	
	public double calcularGastoTarjetaEnDia(LocalDate fecha) {
		double gasto = 0;
		for(Viaje v: viajes) {
			if(v.getFecha().equals(fecha)) {
				gasto += (v.getPrecio()-v.getDescuento());
			}
		}
		return gasto;
	}
	

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) throws Exception {
		if(codigo.length() < 6) throw new Exception("Error: El codigo es incorrecto!");
		this.codigo = codigo;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public List<Viaje> getViajes() {
		return viajes;
	}

	public void setViajes(List<Viaje> viajes) {
		this.viajes = viajes;
	}

	public List<Carga> getCargas() {
		return cargas;
	}

	public void setCargas(List<Carga> cargas) {
		this.cargas = cargas;
	}

	public double getSaldoActual() {
		return saldoActual;
	}

	public void setSaldoActual(double saldoActual) {
		this.saldoActual = saldoActual;
	}
	
	

	@Override
	public String toString() {
		return "Tarjeta [codigo=" + codigo + ", usuario=" + usuario + ", viajes=" + viajes + ", cargas=" + cargas
				+ ", saldoActual=" + saldoActual + "]\n";
	}
	

}
