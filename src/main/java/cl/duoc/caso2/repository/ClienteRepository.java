package cl.duoc.caso2.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import cl.duoc.caso2.model.Cliente;

@Repository
public class ClienteRepository {

    private List<Cliente> clientes = new ArrayList<>();

    public ClienteRepository() {
        clientes.add(new Cliente("maca", "macarena.rau.c@gmail.com", 35));
        clientes.add(new Cliente("juanito", "juanito@gmail.com", 30));
        clientes.add(new Cliente("pepito", "pepito@gmail.com", 33));
    }

    public List<Cliente> obtenerTodos(){
        return clientes;
    }    

    public Cliente guardar(Cliente c){
        clientes.add(c);
        return c;
    }

    public String eliminarPorCorreo(String correo){
        clientes.removeIf(c -> c.getCorreo() == correo);
        return "Cliente eliminado";
    }

}