package com.crediario.bugs.crediario.finaciero.bugs.controller;

import com.crediario.bugs.crediario.finaciero.bugs.entity.Bug;
import com.crediario.bugs.crediario.finaciero.bugs.service.BugService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Primera puerta — recibe peticiones HTTP
@RestController
// Todas las rutas empiezan con /api/bugs
@RequestMapping("/api/bugs")
// Spring inyecta BugService automáticamente
@RequiredArgsConstructor
public class BugController {

    // El Service hace el trabajo
    // Controller solo delega — nunca toca la BD directo
    private final BugService bugService;

    // ─── GET /api/bugs ────────────────────────────────────────────────
    // "Dame todos los bugs"
    @GetMapping
    public ResponseEntity<List<Bug>> obtenerTodos() {
        return ResponseEntity.ok(bugService.obtenerTodos());
        //                    ↑ status 200
        //                         ↑ llama al Service
    }

    // ─── GET /api/bugs/1 ──────────────────────────────────────────────
    // "Dame el bug con id 1"
    @GetMapping("/{id}")
    public ResponseEntity<Bug> obtenerPorId(@PathVariable Long id) {
        //                                   ↑ captura el {id} de la URL
        return ResponseEntity.ok(bugService.obtenerPorId(id));
    }

    // ─── POST /api/bugs ───────────────────────────────────────────────
    // "Crea este nuevo bug"
    @PostMapping
    public ResponseEntity<Bug> crear(@RequestBody Bug bug) {
        //                            ↑ convierte JSON → objeto Bug
        Bug nuevo = bugService.guardar(bug);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        //                    ↑ status 201 = creado exitosamente
    }

    // ─── PUT /api/bugs/1 ──────────────────────────────────────────────
    // "Actualiza el bug con id 1"
    @PutMapping("/{id}")
    public ResponseEntity<Bug> actualizar(@PathVariable Long id,
                                          @RequestBody Bug bug) {
        return ResponseEntity.ok(bugService.actualizar(id, bug));
    }

    // ─── DELETE /api/bugs/1 ───────────────────────────────────────────
    // "Elimina el bug con id 1"
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        bugService.eliminar(id);
        return ResponseEntity.noContent().build();
        //                    ↑ status 204 = éxito sin contenido
    }

}