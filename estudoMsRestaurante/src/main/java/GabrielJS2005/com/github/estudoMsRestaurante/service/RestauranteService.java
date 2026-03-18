package GabrielJS2005.com.github.estudoMsRestaurante.service;

import GabrielJS2005.com.github.estudoMsRestaurante.dto.RestauranteDTO;
import GabrielJS2005.com.github.estudoMsRestaurante.entities.Restaurante;
import GabrielJS2005.com.github.estudoMsRestaurante.exceptions.DatabaseException;
import GabrielJS2005.com.github.estudoMsRestaurante.exceptions.ResourceNotFoundException;
import GabrielJS2005.com.github.estudoMsRestaurante.repositories.RestauranteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RestauranteService {

    @Autowired
    private RestauranteRepository restauranteRepository;

    @Transactional(readOnly = true)
    public List<RestauranteDTO> findAllRestaurantes() {

        return (restauranteRepository.findAll().stream().map(RestauranteDTO::new).toList());

    }

    @Transactional(readOnly = true)
    public RestauranteDTO findRestauranteById(Long id) {

        Restaurante restaurante = restauranteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurante não encontrado. ID: " +
                        id));

        return (new RestauranteDTO(restaurante));

    }

    @Transactional
    public RestauranteDTO saveRestaurante(RestauranteDTO restauranteDTO) {

        try {

            Restaurante restaurante = new Restaurante();

            copyDTOtoRestaurante(restauranteDTO, restaurante);
            restaurante = restauranteRepository.save(restaurante);

            return (new RestauranteDTO(restaurante));

        } catch (DataIntegrityViolationException e) {

            throw new DatabaseException("Não foi possível salvar o restaurante. ID: " +
                    restauranteDTO.getId());

        }

    }

    public void copyDTOtoRestaurante (RestauranteDTO restauranteDTO, Restaurante restaurante) {

        restaurante.setNome(restauranteDTO.getNome());
        restaurante.setEndereco(restauranteDTO.getEndereco());
        restaurante.setCidade(restauranteDTO.getCidade());
        restaurante.setUf(restauranteDTO.getUf());

    }

    @Transactional
    public RestauranteDTO updateRestauranteByID(RestauranteDTO restauranteDTO, Long id) {

        try {

            Restaurante restaurante = restauranteRepository.getReferenceById(id);

            copyDTOtoRestaurante(restauranteDTO, restaurante);
            restaurante = restauranteRepository.save(restaurante);

            return (new RestauranteDTO(restaurante));

        } catch (EntityNotFoundException e) {

            throw new ResourceNotFoundException("Dado não encontrado. ID: " + restauranteDTO.getId());

        }

    }

}//
