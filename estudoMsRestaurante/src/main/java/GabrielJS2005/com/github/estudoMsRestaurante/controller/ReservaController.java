package GabrielJS2005.com.github.estudoMsRestaurante.controller;

import GabrielJS2005.com.github.estudoMsRestaurante.dto.ReservaDTO;
import GabrielJS2005.com.github.estudoMsRestaurante.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @GetMapping
    public ResponseEntity<List<ReservaDTO>> getAllReservas() {

        List<ReservaDTO> list = reservaService.findAllReservas();

        return (ResponseEntity.ok(list));

    }

    @PostMapping
    public ResponseEntity<ReservaDTO> createReserva(@RequestBody @Valid
                                                    ReservaDTO reservaDTO) {

        reservaDTO = reservaService.saveReserva(reservaDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("{id}")
                .buildAndExpand(reservaDTO.getId())
                .toUri();

        return (ResponseEntity.created(uri).body(reservaDTO));

    }

}// class
