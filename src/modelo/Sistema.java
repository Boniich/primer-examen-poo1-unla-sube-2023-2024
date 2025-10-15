package modelo;

import java.util.ArrayList;
import java.util.List;

public class Sistema {

	private List<Usuario> usuarios;
	private List<Tarjeta> tarjetas;
	
	public Sistema() {
		usuarios = new ArrayList<Usuario>();
		tarjetas = new ArrayList<Tarjeta>();
	}
	
	public Usuario traerUsuario(long dni) {
		Usuario u = null;
		int i = 0;
		while(u == null && i < usuarios.size()) {
			if(usuarios.get(i).getDni() == dni) {
				u = usuarios.get(i);
			}
			i++;
		}
		return u;
	}
	
	public boolean agregarUsuario(long dni, String apellido, String nombre) throws Exception {
		
		if(traerUsuario(dni) != null) throw new Exception("Error: el usuario ya esta registrado");
		int id = 1;
		if(!usuarios.isEmpty()) id = usuarios.get(usuarios.size()-1).getId()+1;
		return usuarios.add(new Usuario(id,dni,apellido,nombre));
	}
	
	public boolean agregarTarjeta(String codigo, Usuario usuario) throws Exception {
		
		if(traerTarjeta(codigo) != null) throw new Exception("Error: Ya existe una tarjeta registra con ese codigo");

		return tarjetas.add(new Tarjeta(codigo,usuario));
	}
	
	
	
	public Tarjeta traerTarjeta(String codigo) {
		Tarjeta t = null;
		int i = 0;
		while(t == null && i < tarjetas.size()) {
			if(tarjetas.get(i).getCodigo().equalsIgnoreCase(codigo)) {
				t = tarjetas.get(i);
			}
			i++;
		}
		return t;
	}
	
	public List<Usuario> traerUsuariosSinDaldo(){
		List<Usuario> usuariosSinDaldo = new ArrayList<Usuario>();
		
		for(Tarjeta t: tarjetas) {
			if(t.getSaldoActual() == 0) {
				usuariosSinDaldo.add(t.getUsuario());
			}
		}
		return usuariosSinDaldo;
	}
	
	

	public List<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(List<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	public List<Tarjeta> getTarjetas() {
		return tarjetas;
	}

	public void setTarjetas(List<Tarjeta> tarjetas) {
		this.tarjetas = tarjetas;
	}
	
	
}
