package br.com.fuctura.bibliotecaN.repositories;

import br.com.fuctura.bibliotecaN.models.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Integer> {
}
