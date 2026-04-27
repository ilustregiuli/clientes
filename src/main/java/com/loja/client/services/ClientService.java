package com.loja.client.services;

import com.loja.client.DTO.ClientDTO;
import com.loja.client.entities.Client;
import com.loja.client.repositories.ClientRepository;
import com.loja.client.services.exceptions.DataBaseException;
import com.loja.client.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    // BUSCAR REGISTROS 🔎
    // ****************************************************************************************
    // POR ID
    @Transactional(readOnly = true)
    public ClientDTO findByID(Long id) {
        Client client = clientRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Recurso não encontrado.")) ;
        return new ClientDTO(client);
    }

    @Transactional(readOnly = true)
    public Page<ClientDTO> findAll(Pageable pageable) {
        Page<Client> clientList = clientRepository.findAll(pageable);
        return clientList.map( x -> new ClientDTO(x));
    }
    // ******************************************************************************************

    // CRIANDO NOVO REGISTRO 📝
    // ******************************************************************************************
    @Transactional
    public ClientDTO insert(ClientDTO clientDTO) {
        Client client = new Client(clientDTO);
        client = clientRepository.save(client);
        return new ClientDTO(client);
    }
    // ******************************************************************************************

    // ATUALIZANDO REGISTRO
    // ******************************************************************************************
    @Transactional
    public ClientDTO update(Long id, ClientDTO clientDTO) {
        try {
            Client client = clientRepository.getReferenceById(id);
            copyDtoToEntity(client, clientDTO);
            client = clientRepository.save(client);
            return new ClientDTO(client);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException(e.getMessage());
        }
    }
    // ******************************************************************************************

    // DELETANDO REGISTRO
    // ******************************************************************************************
    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) {
        if(!clientRepository.existsById(id)) {
            throw new ResourceNotFoundException("ID não existe para ser deletado.");
        }
        try {
            clientRepository.deleteById(id);
        } catch (DataIntegrityViolationException e){
            throw new DataBaseException("Falha de integridade referencial");
        }

    }
    // ******************************************************************************************



    // METODO AUXILIAR PARA CONVERSAO DE DTO PARA CLIENT 🔁
    private void copyDtoToEntity (Client client, ClientDTO clientDTO) {
        client.setName(clientDTO.getName());
        client.setCpf(clientDTO.getCpf());
        client.setIncome(clientDTO.getIncome());
        client.setBirthDate(clientDTO.getBirthDate());
        client.setChildren(clientDTO.getChildren());
    }

}
