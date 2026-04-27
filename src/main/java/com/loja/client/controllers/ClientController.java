package com.loja.client.controllers;

import com.loja.client.DTO.ClientDTO;
import com.loja.client.entities.Client;
import com.loja.client.services.ClientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    // BUSCAR REGISTROS POR ID E TODOS (PAGINADOS)
    // ****************************************************************************************
    @GetMapping(value = "/{id}")
    public ResponseEntity<ClientDTO> findById(@PathVariable Long id) {
        ClientDTO clientDTO = clientService.findByID(id);
        // Envio da reposta personalizada (OK) e envio do DTO no corpo da resposta
        return ResponseEntity.ok(clientDTO);
    }

    @GetMapping
    public ResponseEntity<Page<ClientDTO>> findAll(Pageable pageable) {
        return ResponseEntity.ok(clientService.findAll(pageable));
    }
    // ******************************************************************************************

    // CRIANDO NOVO REGISTRO
    // ******************************************************************************************
    @PostMapping
    public ResponseEntity<ClientDTO> insert(@Valid @RequestBody ClientDTO clientDTO) {
        clientDTO = clientService.insert(clientDTO);

        // criação da URI 🔽
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(clientDTO.getId())
                .toUri();

        // retorna a resposta 🔽 com a URI do objeto criado com o objeto no corpo
        return ResponseEntity.created(uri).body(clientDTO); // reposta "created" = 201
    }
    // ******************************************************************************************

    // ATUALIZANDO REGISTRO
    // ******************************************************************************************
    @PutMapping(value = "/{id}")
    public ResponseEntity<ClientDTO> update(@PathVariable Long id, @Valid @RequestBody ClientDTO clientDTO) {
        clientDTO = clientService.update(id, clientDTO);
        // Envio da reposta personalizada (OK) e envio do DTO no corpo da resposta
        return ResponseEntity.ok(clientDTO);
    }
    // ******************************************************************************************

    // DELETANDO REGISTRO
    // ******************************************************************************************
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        clientService.delete(id);
        return ResponseEntity.noContent().build(); // reposta "deletado com sucesso" = 204
    }
    // ******************************************************************************************

}
