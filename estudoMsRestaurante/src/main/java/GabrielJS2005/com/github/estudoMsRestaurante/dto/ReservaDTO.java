package GabrielJS2005.com.github.estudoMsRestaurante.dto;

import GabrielJS2005.com.github.estudoMsRestaurante.entities.Reserva;
import GabrielJS2005.com.github.estudoMsRestaurante.entities.Restaurante;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ReservaDTO {

    private Long id;

    @NotNull(message = "Este campo é requerido!")
    @FutureOrPresent(message = "A data deve ser igual ou maior que a data atual")
    private LocalDate dataReserva;

    @NotBlank(message = "Este campo é requerido!")
    @Size(min = 5, max = 120, message = "Este campo deve ter de 5 a 120 caractéres!")
    private String nomeCliente;

    @NotNull(message = "Este campo é requerido!")
    @Min(value = 1, message = "Este campo deve ter pelo menos 1 unidade!")
    private Integer qtdPessoas;

    @NotNull(message = "Campo restaurante é requerido!")
    private RestauranteDTO restaurante;

    public ReservaDTO(Reserva reserva) {

        id = reserva.getId();
        dataReserva = reserva.getDataReserva();
        nomeCliente = reserva.getNomeCliente();
        qtdPessoas = reserva.getQtdPessoas();
        restaurante = new RestauranteDTO(reserva.getRestaurante());

    }

}
