package tn.esprit.autoloc.web.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IClient;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ClientController {

    private final IClient iClient;


    @PostMapping("/clients")
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDto addClient(@Valid @RequestBody ClientRequestDto dto) {
        return iClient.addClient(dto);
    }


    @GetMapping("/clients/{id}")
    public ClientResponseDto getClient(@PathVariable("id") Long id) {
        return iClient.getClientById(id);
    }

    @GetMapping("/Client/GetALL")
    public List<Client> getAllClient() {
        return iClient.recupererClients();
    }

    @PutMapping("/Client/updateClient")
    public Client updateClient(@RequestBody Client client) {
        return iClient.modifierClient(client);
    }

    @DeleteMapping("/Client/DeleteClient/{idClient}")
    public void deleteClient(@PathVariable("idClient") Long id) {
        iClient.supprimerClient(id);
    }
}