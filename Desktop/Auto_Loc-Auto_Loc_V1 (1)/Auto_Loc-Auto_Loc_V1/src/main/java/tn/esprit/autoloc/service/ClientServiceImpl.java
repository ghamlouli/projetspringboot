package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Mapper.IClientMapper;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClient {

    private final IClientRepository clientRepository;
    private final IClientMapper clientMapper;

    @Override
    public Client ajouterClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public List<Client> recupererClients() {
        return clientRepository.findAll();
    }

    @Override
    public Client recupererClientById(Long idClient) {
        return clientRepository.findById(idClient).orElse(null);
    }
    @Override
    public Client modifierClient(Client client) {
        return clientRepository.save(client);
    }
    @Override
    public void supprimerClient(Long idClient) {
        clientRepository.deleteById(idClient);
    }

    @Override
    public ClientResponseDto addClient(ClientRequestDto dto) {

        Client client = clientMapper.toEntity(dto);
        client.setDateInscription(LocalDate.now());      // + import java.time.LocalDate;

        Client savedClient = clientRepository.save(client);

        return clientMapper.toDto(savedClient);
    }

    @Override
    public ClientResponseDto getClientById(Long id) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Client introuvable"));

        return clientMapper.toDto(client);
    }
}
