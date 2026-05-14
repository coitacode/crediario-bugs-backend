package com.crediario.bugs.crediario.finaciero.bugs.service;

// Importamos la entidad Bug (el molde)
import com.crediario.bugs.crediario.finaciero.bugs.entity.Bug;
// Importamos el Repository (el archivista)
import com.crediario.bugs.crediario.finaciero.bugs.repository.BugRepository;
// @Service le dice a Spring "esta clase es un Service"
import org.springframework.stereotype.Service;
// @RequiredArgsConstructor genera el constructor con los atributos final
import lombok.RequiredArgsConstructor;
// List es la colección que regresa findAll()
import java.time.LocalDate;
import java.util.List;

// Le dice a Spring que esta clase es un Service
// Spring la registra y la administra automáticamente
@Service
// Genera el constructor — así Spring inyecta BugRepository automáticamente
@RequiredArgsConstructor
public class BugService {

    // El archivista — Spring lo inyecta solo gracias a @RequiredArgsConstructor
    // final = obligatorio, no puede ser null
    private final BugRepository bugRepository;

    // ─── OBTENER TODOS ────────────────────────────────────────────────
    // Va a MySQL y trae todos los bugs
    // List<Bug> = una lista de objetos Bug
    public List<Bug> obtenerTodos() {
        return bugRepository.findAll(); // findAll() viene gratis con JpaRepository
    }

    // ─── OBTENER POR ID ───────────────────────────────────────────────
    // Busca un bug específico por su id
    // Si no existe → lanza un error con mensaje
    public Bug obtenerPorId(Long id) {
        return bugRepository.findById(id)
                // findById regresa Optional<Bug>
                // orElseThrow = "si no existe, lanza este error"
                .orElseThrow(() -> new RuntimeException("Bug no encontrado: " + id));
    }

    // ─── GUARDAR ──────────────────────────────────────────────────────
    // Recibe un objeto Bug y lo guarda en MySQL
    // save() inserta si es nuevo, actualiza si ya existe
    public Bug guardar(Bug bug) {
        if (bug.getFechaReporte() == null) {
            bug.setFechaReporte(LocalDate.now());
        }
        return bugRepository.save(bug);
    }

    // ─── ACTUALIZAR ───────────────────────────────────────────────────
    // Busca el bug existente por id
    // Le cambia los campos con los datos nuevos
    // Lo guarda de nuevo en MySQL
    public Bug actualizar(Long id, Bug datoNuevos) {
        // Primero verificamos que existe
        Bug existente = obtenerPorId(id);

        // Actualizamos solo los campos que pueden cambiar
        existente.setTitulo(datoNuevos.getTitulo());
        existente.setDescripcion(datoNuevos.getDescripcion());
        existente.setModuloPantalla(datoNuevos.getModuloPantalla());
        existente.setPrioridad(datoNuevos.getPrioridad());
        existente.setEstado(datoNuevos.getEstado());
        existente.setReportadoPor(datoNuevos.getReportadoPor());
        existente.setAsignadoA(datoNuevos.getAsignadoA());
        existente.setComentarios(datoNuevos.getComentarios());
        existente.setVersion(datoNuevos.getVersion());
        existente.setNotas(datoNuevos.getNotas());
        existente.setTicket(datoNuevos.getTicket());

        // Guardamos el objeto modificado
        return bugRepository.save(existente);
    }

    // ─── ELIMINAR ─────────────────────────────────────────────────────
    // Verifica que existe y lo elimina de MySQL
    public void eliminar(Long id) {
        // Verificamos que existe antes de eliminar
        if (!bugRepository.existsById(id)) {
            throw new RuntimeException("Bug no encontrado: " + id);
        }
        bugRepository.deleteById(id);
    }

}