package br.com.fiap.especialista.infra.addapter.outbound.controller;

import br.com.fiap.especialista.application.usecase.inbound.atualizar.Atualizar;
import br.com.fiap.especialista.application.usecase.inbound.atualizar.AtualizarInput;
import br.com.fiap.especialista.application.usecase.inbound.atualizar.AtualizarOutput;
import br.com.fiap.especialista.application.usecase.inbound.buscar.Buscar;
import br.com.fiap.especialista.application.usecase.inbound.buscar.BuscarOutput;
import br.com.fiap.especialista.application.usecase.inbound.cadastrar.Cadastrar;
import br.com.fiap.especialista.application.usecase.inbound.cadastrar.CadastrarInput;
import br.com.fiap.especialista.application.usecase.inbound.cadastrar.CadastrarOutput;
import br.com.fiap.especialista.application.usecase.inbound.desativar.Desativar;
import br.com.fiap.especialista.application.usecase.inbound.desativar.DesativarOutput;
import br.com.fiap.especialista.application.usecase.inbound.examinar.Examinar;
import br.com.fiap.especialista.application.usecase.inbound.examinar.ExaminarOutput;
import br.com.fiap.especialista.application.usecase.inbound.listar.Listar;
import br.com.fiap.especialista.application.usecase.inbound.listar.ListarOutput;
import br.com.fiap.especialista.application.usecase.inbound.localizar.Localizar;
import br.com.fiap.especialista.application.usecase.inbound.localizar.LocalizarOutput;
import br.com.fiap.especialista.infra.addapter.inbound.dto.EspecialistaDTO;
import br.com.fiap.especialista.infra.addapter.inbound.dto.EspecialistaNovoDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/especialista")
public class EspecialistaController {
    private final Atualizar atualizar;
    private final Buscar buscar;
    private final Cadastrar cadastrar;
    private final Desativar desativar;
    private final Listar listar;
    private final Localizar localizar;
    private final Examinar examinar;

    public EspecialistaController(Atualizar atualizar, Buscar buscar, Cadastrar cadastrar, Desativar desativar, Listar listar, Localizar localizar, Examinar examinar) {
        this.atualizar = atualizar;
        this.buscar = buscar;
        this.cadastrar = cadastrar;
        this.desativar = desativar;
        this.listar = listar;
        this.localizar = localizar;
        this.examinar = examinar;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<ListarOutput>> listar() {
        return ResponseEntity.status(HttpStatus.OK).body(listar.listar());
    }

    @GetMapping("/buscar/{idEspecialista}")
    public ResponseEntity<BuscarOutput> buscar(@PathVariable String idEspecialista) {
        return ResponseEntity.status(HttpStatus.OK).body(buscar.buscar(idEspecialista));
    }

    @GetMapping("/localizar/{cep}")
    public ResponseEntity<List<LocalizarOutput>> localizar(@PathVariable String cep) {
        return ResponseEntity.status(HttpStatus.OK).body(localizar.localizar(cep));
    }

    @DeleteMapping("/desativar/{idEspecialista}")
    public ResponseEntity<DesativarOutput> desativar(@PathVariable String idEspecialista) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(desativar.desativar(idEspecialista));
    }

    @PutMapping("/atualizar")
    public ResponseEntity<AtualizarOutput> atualizar(@RequestBody EspecialistaDTO especialista) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(atualizar.atualizar(AtualizarInput.from(EspecialistaDTO.to(especialista))));
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<CadastrarOutput> cadastrar(@RequestBody EspecialistaNovoDTO especialista) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cadastrar.cadastrar(CadastrarInput.from(EspecialistaNovoDTO.to(especialista))));
    }

    @GetMapping("/examinar/{especializacao}")
    public ResponseEntity<List<ExaminarOutput>> examinar (@PathVariable(value = "especializacao") String especializacao) {
        return ResponseEntity.status(HttpStatus.OK).body(examinar.examinar(especializacao));
    }

}
