package Controller;

import model.Libro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import service.LibroService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/libro")
@CrossOrigin(origins = "http://localhost:5173")
public class LibroController {

    @Autowired
    private LibroService libroServicio;

    // Leer todos los Libro
    @GetMapping
    public List<Libro> mostrarLibro() {
        return libroServicio.obtenerTodos();
    }

    // Guardar nuevo libro
    @PostMapping
    public Libro guardarlibro(@RequestBody Libro libro) {
        return libroServicio.guardar(libro);
    }

    // Buscar libro por ID
    @GetMapping("/{id}")
    public Optional<Libro> buscarLibroId(@PathVariable String id) {
        return libroServicio.obtenerPorId(id);
    }

    // Actualizar libro
    @PutMapping("/{id}")
    public Libro actualizarLibro(@PathVariable String id, @RequestBody Libro libro) {
        Optional<Libro> libroOptional = libroServicio.obtenerPorId(id);
        if (libroOptional.isPresent()) {
            Libro existente = libroOptional.get();
            existente.setTitulo(libro.getTitulo());
            existente.setGenero(libro.getGenero());
            existente.setStock(libro.getStock());
            existente.setPrecio(libro.getPrecio());
            return libroServicio.guardar(existente);
        }
        return null;
    }

    // Eliminar Libro
    @DeleteMapping("/{id}")
    public void eliminarLibro(@PathVariable String id) {
        libroServicio.eliminar(id);
    }

    // Buscar por género
    @GetMapping("/genero/{genero}")
    public List<Libro> obtenerPorGenero(@PathVariable String genero) {
        return libroServicio.obtenerPorGenero(genero);
    }

    // Buscar por Autor
    @GetMapping("/autor/{autor}")
    public List<Libro> obtenerPorAutor(@PathVariable String autor) {
        return libroServicio.obtenerPorAutor(autor);
    }
}
