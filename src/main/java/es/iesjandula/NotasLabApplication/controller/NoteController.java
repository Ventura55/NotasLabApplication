package es.iesjandula.NotasLabApplication.controller;

import es.iesjandula.NotasLabApplication.model.Note;
import es.iesjandula.NotasLabApplication.repository.NoteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteRepository repo;

    public NoteController(NoteRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Note> listMine(Authentication auth) {
        return repo.findByOwnerUsername(auth.getName());
    }

    // DEFECTO 1 (IDOR / CWE-639): No verifica si note.getOwnerUsername() coincide con auth.getName()
    @GetMapping("/{id}")
    public ResponseEntity<Note> getById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DEFECTO 2 (Validación de datos): No valida campos obligatorios ni longitudes
    @PostMapping
    public ResponseEntity<Note> create(@RequestBody Note input, Authentication auth) {
        Note saved = repo.save(new Note(input.getTitle(), input.getContent(), auth.getName()));
        return ResponseEntity.status(201).body(saved);
    }
}