package GabrielJS2005.com.github.estudoMsRestaurante.dto;

import GabrielJS2005.com.github.estudoMsRestaurante.entities.Restaurante;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class RestauranteDTO {

    private Long id;

    @NotBlank(message = "Este campo é requerido!")
    @Size(min = 5, max = 120, message = "Este campo deve ter de 5 a 120 caractéres!")
    private String nome;

    @NotBlank(message = "Este campo é requerido!")
    @Size(min = 5, max = 120, message = "Este campo deve ter de 5 a 120 caractéres!")
    private String endereco;

    @NotBlank(message = "Este campo é requerido!")
    @Size(min = 3, max = 100, message = "Este campo deve ter de 3 a 100 caractéres!")
    private String cidade;

    @NotBlank(message = "Este campo é requerido!")
    @Size(min = 2, max = 2, message = "Este campo deve ter exatamente 2 caractéres!")
    private String uf;

    public RestauranteDTO(Restaurante restaurante) {

        id = restaurante.getId();
        nome = restaurante.getNome();
        endereco = restaurante.getEndereco();
        cidade = restaurante.getCidade();
        uf = restaurante.getUf();

    }

}// class
