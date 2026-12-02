package com.techlab.api_techlab.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.techlab.api_techlab.dto.ProductoConCategoria;
import com.techlab.api_techlab.exception.ProductoDuplicadoException;
import com.techlab.api_techlab.exception.ProductoNoEncontradoException;
import com.techlab.api_techlab.model.Categoria;
import com.techlab.api_techlab.model.Producto;
import com.techlab.api_techlab.repository.CategoriaRepository;
import com.techlab.api_techlab.repository.ProductoRepository;
import com.techlab.api_techlab.util.Validador;

@Service // crea una instancia cuando arranca el programa y los datos siguen en memoria
public class ProductoService {

    private final ProductoRepository repository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository repository, CategoriaRepository categoriaRepository) {
        this.repository = repository;
        this.categoriaRepository = categoriaRepository;
    }

    // GET /productos
    public List<Producto> listarTodos() {
        return repository.findAll();
    }

    // GET /productos/{id}
    public Producto obtenerPorId(int id) {
        Optional<Producto> resultado = repository.findById(id);
        if (resultado.isEmpty()) {
            throw new ProductoNoEncontradoException("No se encontró el producto con el ID indicado");
        }
        return resultado.get();
    }

    // POST /productos
    public Producto guardar(Producto p) {
        Validador.validarNombre(p.getNombre());
        Validador.validarPrecio(p.getPrecio());
        Validador.validarStock(p.getStock());

        // validarNombreUnico(p.getNombre());

        p.setId(0);
        p.setCategoria(obtenerCategoria(p));
        return repository.save(p);

    }

    // PUT /productos/{id}
    public Producto actualizar(int id, Producto datos) {
        Producto p = obtenerPorId(id);

        // validamos datos antes de aplicarlos
        Validador.validarNombre(datos.getNombre());
        Validador.validarPrecio(datos.getPrecio());
        Validador.validarStock(datos.getStock());

        // se repite solo el nombre del mismo producto
        if (repository.existsByNombreIgnoreCaseAndIdNot(datos.getNombre(), id)) {
            throw new ProductoDuplicadoException("Ya existe un producto con el nombre " + datos.getNombre());
        }

        p.setNombre(datos.getNombre());
        p.setPrecio(datos.getPrecio());
        p.setStock(datos.getStock());
        p.setCategoria(obtenerCategoria(datos));

        return repository.save(p);

    }

    // DELETE /productos/{id}
    public void eliminar(int id) {
        Producto p = obtenerPorId(id);
        repository.delete(p);
    }

    // GET /productos/categoria/{categoria}
    public List<Producto> listarPorCategoria(String categoria) {
        return repository.findByCategoriaNombre(categoria);
    }

    // Comprobar que la categoria enviada exista en la base y la devuelve completa
    private Categoria obtenerCategoria(Producto p) {
        if (p.getCategoria() == null) {
            throw new IllegalArgumentException("La categoria es obligatoria.");
        }
        int idCategoria = p.getCategoria().getId();
        Optional<Categoria> resultado = categoriaRepository.findById(idCategoria);
        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("No existe la categoria con id " + idCategoria);
        }
        return resultado.get();
    }

    // GET /productos?nombre=cafe
    public List<Producto> buscarPorNombre(String texto) {
        return repository.findByNombreContainingIgnoreCase(texto);
    }

    // GET /productos/valor-inventario
    public BigDecimal calcularValorInventario() {
        BigDecimal valor = repository.calcularValorInventario();
        if (valor == null) {
            return BigDecimal.ZERO;
        }
        return valor;
    }

    // GET /productos/con-categoria
    public List<ProductoConCategoria> listarConCategoria() {
        return repository.listarConCategoria();
    }

}
