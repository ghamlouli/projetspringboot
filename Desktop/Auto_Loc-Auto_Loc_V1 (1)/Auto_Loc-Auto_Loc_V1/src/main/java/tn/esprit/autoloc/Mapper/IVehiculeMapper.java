package tn.esprit.autoloc.Mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeResponseDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IVehiculeMapper {

    VehiculeResponseDto toDto(Vehicule vehicule);

    List<VehiculeResponseDto> toDtoList(List<Vehicule> vehicules);
}