package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;

public interface IClient {

    Client ajouterClient(Client client);

    List<Client> recupererClients();

    Client recupererClientById(Long idClient);
    Client modifierClient(Client client);
    void supprimerClient(Long idClient);
    ClientResponseDto addClient(ClientRequestDto dto);

    ClientResponseDto getClientById(Long idClient);

}