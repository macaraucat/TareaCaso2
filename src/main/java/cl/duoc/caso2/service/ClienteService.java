package cl.duoc.caso2.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.duoc.caso2.model.Cliente;
import cl.duoc.caso2.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepo;

    public List<Cliente> getAll(){
        return clienteRepo.obtenerTodos();
    }

    public Cliente save(Cliente c){
        return clienteRepo.guardar(c);
    }

    public String deleteByEmail(String email){
        return clienteRepo.eliminarPorCorreo(email);
    }

}
