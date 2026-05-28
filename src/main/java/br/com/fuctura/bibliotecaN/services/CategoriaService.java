package br.com.fuctura.bibliotecaN.services;

import br.com.fuctura.bibliotecaN.exceptions.ListEmptyException;
import br.com.fuctura.bibliotecaN.exceptions.ObjectNotFoundException;
import br.com.fuctura.bibliotecaN.models.Categoria;
import br.com.fuctura.bibliotecaN.repositories.CategoriaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public Categoria buscarPorId(Integer id) {
        log.info("CategoriaService.buscarPorId() called with id={}", id);
        Optional<Categoria> cat = categoriaRepository.findById(id);
        //return cat.orElseThrow(() -> new ObjectNotFoundException("Categoria não encontrada com este id: " + id));
        if (cat.isPresent()) {
            return cat.get();
        } else {
            throw new ObjectNotFoundException("Categoria não encontrada com este id: " + id);
        }
    }

    public Categoria buscarPorNome(String nome) {
        Optional<Categoria> cat = categoriaRepository.findByNomeContainingIgnoreCase(nome);
        if (cat.isPresent()) {
            return cat.get();
        }
        throw new ObjectNotFoundException("Categoria não encontrada com este nome: " + nome);
    }

    public List<Categoria> buscarTodos() {
        List<Categoria> list = categoriaRepository.findAll();
        if (!list.isEmpty()) {
            return list;
        } else {
            throw new ListEmptyException("Não existem categorias cadastradas");
        }
    }
    public Categoria save(Categoria categoria) {
        procurarPorNome(categoria);
        return categoriaRepository.save(categoria);
    }

    public Categoria atualizar(Categoria categoria) {
        buscarPorId(categoria.getId());
        procurarPorNome(categoria);
        return categoriaRepository.save(categoria);
    }

    public void delete(Integer id) {
        Categoria cat = buscarPorId(id);
        if (!cat.getLivros().isEmpty()) {
            throw new DataIntegrityViolationException("Categoria possui livros não pode ser deletada: " + cat.getNome());
        }
        categoriaRepository.deleteById(id);
    }

    private void procurarPorNome(Categoria categoria) {
        Optional<Categoria> cat = categoriaRepository.findByNomeIgnoreCase(categoria.getNome());
        if (cat.isPresent()) {
            if (cat.get().getId() != categoria.getId()) {
                throw new IllegalArgumentException("Categoria já cadastrada com este nome: " + categoria.getNome());
            }
        }
    }
}
