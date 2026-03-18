package GabrielJS2005.com.github.estudoMsRestaurante.service;

import GabrielJS2005.com.github.estudoMsRestaurante.dto.ReservaDTO;
import GabrielJS2005.com.github.estudoMsRestaurante.dto.RestauranteDTO;
import GabrielJS2005.com.github.estudoMsRestaurante.entities.Reserva;
import GabrielJS2005.com.github.estudoMsRestaurante.entities.Restaurante;
import GabrielJS2005.com.github.estudoMsRestaurante.exceptions.DatabaseException;
import GabrielJS2005.com.github.estudoMsRestaurante.repositories.ReservaRepository;
import GabrielJS2005.com.github.estudoMsRestaurante.repositories.RestauranteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private RestauranteRepository restauranteRepository;

    @Transactional(readOnly = true)
    public List<ReservaDTO> findAllReservas() {

        return (reservaRepository.findAll().stream().map(ReservaDTO::new).toList());

    }

    @Transactional
    public ReservaDTO saveReserva(ReservaDTO reservaDTO) {

        try {

            Reserva reserva = new Reserva();
            copyDTOtoReserva(reservaDTO, reserva);
            reserva = reservaRepository.save(reserva);

            return (new ReservaDTO(reserva));

        } catch (DataIntegrityViolationException e) {

            throw new DatabaseException("Não foi possível salvar o restaurante. ID: " +
                    reservaDTO.getId());

        }

    }

    public void copyDTOtoReserva(ReservaDTO reservaDTO, Reserva reserva) {

        reserva.setDataReserva(reservaDTO.getDataReserva());
        reserva.setNomeCliente(reservaDTO.getNomeCliente());
        reserva.setQtdPessoas(reservaDTO.getQtdPessoas());

        Restaurante restaurante = restauranteRepository
                .getReferenceById(reservaDTO.getRestaurante().getId());

        reserva.setRestaurante(restaurante);

    }

}// class
