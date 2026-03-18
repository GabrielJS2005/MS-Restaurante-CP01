package GabrielJS2005.com.github.estudoMsRestaurante.controller;

import GabrielJS2005.com.github.estudoMsRestaurante.dto.RestauranteDTO;
import GabrielJS2005.com.github.estudoMsRestaurante.service.RestauranteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/restaurantes")
public class RestauranteController {

    @Autowired
    private RestauranteService restauranteService;

    @GetMapping
    public ResponseEntity<List<RestauranteDTO>> getAllRestaurantes() {

        List<RestauranteDTO> list = restauranteService.findAllRestaurantes();

        return (ResponseEntity.ok(list));

    }

    @GetMapping("/{id}")
    public ResponseEntity<RestauranteDTO> getRestauranteByID(@PathVariable Long id) {

        RestauranteDTO restauranteDTO = restauranteService.findRestauranteById(id);

        return (ResponseEntity.ok(restauranteDTO));

    }

    @PostMapping
    public ResponseEntity<RestauranteDTO> createRestaurante(@RequestBody @Valid
                                                            RestauranteDTO restauranteDTO) {

        restauranteDTO = restauranteService.saveRestaurante(restauranteDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/id")
                .buildAndExpand(restauranteDTO.getId())
                .toUri();

        return (ResponseEntity.created(uri).body(restauranteDTO));

    }

    @PutMapping("/{id}")
    public  ResponseEntity<RestauranteDTO> subscribeRestaurante(@RequestBody @Valid
                                                                RestauranteDTO restauranteDTO,
                                                                @PathVariable Long id) {

        restauranteDTO = restauranteService.updateRestauranteByID(restauranteDTO, id);

        return (ResponseEntity.ok(restauranteDTO));

    }

}// class
