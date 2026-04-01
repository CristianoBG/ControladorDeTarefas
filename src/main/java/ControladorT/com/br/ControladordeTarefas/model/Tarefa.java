package ControladorT.com.br.ControladordeTarefas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tarefas")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A descrição não pode estar em branco")
    @Size(min = 3, max = 255, message = "A descrição deve ter entre 3 e 255 caracteres")
    @Column(nullable = false)
    private String descricao;

    @Builder.Default
    @Column(nullable = false)
    private Boolean concluida = false;
}