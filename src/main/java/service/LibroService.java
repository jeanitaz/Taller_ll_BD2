package service;

import model.Libro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.LibroRepository;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> obtenerTodos() {
        return libroRepository.findAll();
    }

    public Optional<Libro> obtenerPorId(String id) {
        return libroRepository.findById(id);
    }

    public Libro guardar(Libro libro) {
        return libroRepository.save(libro);
    }

    public void eliminar(String id) {
        libroRepository.deleteById(id);
    }

    public List<Libro> obtenerPorGenero(String genero) {
        return libroRepository.findByGenero(genero);
    }
    public List<Libro> obtenerPorAutor(String autor) {
        return libroRepository.findByAutor(autor);
    }
}
