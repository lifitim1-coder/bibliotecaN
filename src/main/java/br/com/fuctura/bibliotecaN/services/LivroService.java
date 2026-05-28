package br.com.fuctura.bibliotecaN.services;

import br.com.fuctura.bibliotecaN.exceptions.ObjectNotFoundException;
import br.com.fuctura.bibliotecaN.models.Livro;
import br.com.fuctura.bibliotecaN.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public Livro buscarPorId(Integer id) {
        Optional<Livro> livro = livroRepository.findById(id);
        if (livro.isPresent()) {
            return livro.get();
        }
        throw new ObjectNotFoundException("Livro não encontrado! Id: " + id);
    }
}
