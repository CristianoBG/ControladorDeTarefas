package ControladorT.com.br.ControladordeTarefas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TarefaRequest {

    @NotBlank(message = "A descrição não pode estar em branco")
    @Size(min = 3, max = 255, message = "A descrição deve ter entre 3 e 255 caracteres")
    private String descricao;

    private Boolean concluida = false;
}
