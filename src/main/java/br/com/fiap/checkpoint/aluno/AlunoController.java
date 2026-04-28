package br.com.fiap.checkpoint.aluno;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
    private final AlunoRepository repo;

    public AlunoController(AlunoRepository repo) {
        this.repo = repo;
        if (repo.count() == 0) {
            repo.save(new Aluno("Miguel Silva", "miguel@fiap.com.br", "RM565492"));
            repo.save(new Aluno("Ana Souza", "ana@fiap.com.br", "RM123456"));
            repo.save(new Aluno("Carlos Lima", "carlos@fiap.com.br", "RM789012"));
        }
    }

    @GetMapping
    public List<Aluno> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Aluno> buscar(@PathVariable Long id) {
        return repo.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Aluno criar(@RequestBody Aluno aluno) {
        return repo.save(aluno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aluno> atualizar(@PathVariable Long id, @RequestBody Aluno aluno) {
        return repo.findById(id).map(a -> {
            a.setNome(aluno.getNome());
            a.setEmail(aluno.getEmail());
            a.setRm(aluno.getRm());
            return ResponseEntity.ok(repo.save(a));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
