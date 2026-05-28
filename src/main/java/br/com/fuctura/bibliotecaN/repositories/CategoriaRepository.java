package br.com.fuctura.bibliotecaN.repositories;

import br.com.fuctura.bibliotecaN.models.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

    //@Query("SELECT c FROM Categoria c WHERE LOWER(c.nome) LIKE LOWER(CONCAT('%', :nome, '%'))")
    Optional<Categoria> findByNomeContainingIgnoreCase(String nome);
    Optional<Categoria> findByNomeIgnoreCase(String nome);
}
