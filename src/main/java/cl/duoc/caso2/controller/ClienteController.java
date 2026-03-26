package cl.duoc.caso2.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import cl.duoc.caso2.model.Cliente;
import cl.duoc.caso2.service.ClienteService;
import lombok.RequiredArgsConstructor;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RequestMapping("/api/v1/clientes")
@RestController
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping("")
    public ResponseEntity <List<Cliente>> getAll() {
        return ResponseEntity.ok(clienteService.getAll());
    }
    
    @PostMapping("")
    public ResponseEntity <Cliente> post(@RequestBody Cliente c) {
        return ResponseEntity.status(201).body(clienteService.save(c));
    }
    
    @DeleteMapping("/{email}")
    public ResponseEntity <?> delete(@RequestParam String email){
        if(email != null){
            return ResponseEntity.ok(clienteService.deleteByEmail(email));
        }else{
            return ResponseEntity.status(204).body("null");
        }        
    }
}