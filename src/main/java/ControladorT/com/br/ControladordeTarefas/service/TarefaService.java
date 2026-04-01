package ControladorT.com.br.ControladordeTarefas.service;

import ControladorT.com.br.ControladordeTarefas.dto.TarefaRequest;
import ControladorT.com.br.ControladordeTarefas.exception.TarefaNotFoundException;
import ControladorT.com.br.ControladordeTarefas.model.Tarefa;
import ControladorT.com.br.ControladordeTarefas.repository.TarefaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    @Transactional(readOnly = true)
    public List<Tarefa> listarTodas() {
        log.info("Listando todas as tarefas");
        return tarefaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Tarefa buscarPorId(Long id) {
        log.info("Buscando tarefa com id: {}", id);
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new TarefaNotFoundException(id));
    }

    @Transactional
    public Tarefa criar(TarefaRequest request) {
        log.info("Criando nova tarefa: {}", request.getDescricao());
        Tarefa tarefa = Tarefa.builder()
                .descricao(request.getDescricao())
                .concluida(request.getConcluida() != null ? request.getConcluida() : false)
                .build();
        return tarefaRepository.save(tarefa);
    }

    @Transactional
    public Tarefa atualizar(Long id, TarefaRequest request) {
        log.info("Atualizando tarefa com id: {}", id);
        Tarefa tarefa = buscarPorId(id);
        tarefa.setDescricao(request.getDescricao());
        tarefa.setConcluida(request.getConcluida() != null ? request.getConcluida() : tarefa.getConcluida());
        return tarefaRepository.save(tarefa);
    }

    @Transactional
    public void deletar(Long id) {
        log.info("Deletando tarefa com id: {}", id);
        Tarefa tarefa = buscarPorId(id);
        tarefaRepository.delete(tarefa);
    }
}
