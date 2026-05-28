package br.com.fuctura.bibliotecaN.controllers;

import br.com.fuctura.bibliotecaN.dtos.CategoriaDto;
import br.com.fuctura.bibliotecaN.models.Categoria;
import br.com.fuctura.bibliotecaN.services.CategoriaService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private ModelMapper modelMapper;

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDto> buscarPorId(@PathVariable Integer id) {
        //log.info("GET /categoria/{} - buscarPorId() called", id);
        Categoria cat = categoriaService.buscarPorId(id);
        //log.info("Result buscarPorId id={} -> {}", id, cat);
        CategoriaDto categoriaDto = modelMapper.map(cat, CategoriaDto.class);
        return ResponseEntity.ok().body(categoriaDto);
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<CategoriaDto> buscarPorNome(@PathVariable String nome) {
        Categoria cat = categoriaService.buscarPorNome(nome);
        return ResponseEntity.ok().body(modelMapper.map(cat, CategoriaDto.class));

    }

    @GetMapping
    public ResponseEntity<List<CategoriaDto>> buscarTodos() {
        //log.info("GET /categoria - buscarTodos() called");
        List<Categoria> list = categoriaService.buscarTodos();
        //.info("Result buscarTodos -> count={}", list == null ? 0 : list.size());
        return ResponseEntity.ok().body(list.stream().map(x -> modelMapper.
                map(x, CategoriaDto.class)).collect(Collectors.toList()));
    }

    @PostMapping
    public ResponseEntity<CategoriaDto> save(@Valid @RequestBody CategoriaDto categoriaDto) {
        Categoria cat = categoriaService.save(modelMapper.map(categoriaDto, Categoria.class));
        return ResponseEntity.ok().body(modelMapper.map(cat, CategoriaDto.class));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDto> atualizar(@PathVariable Integer id,@Valid @RequestBody CategoriaDto categoriaDto) {
        categoriaDto.setId(id);
        Categoria cat = categoriaService.atualizar(modelMapper.map(categoriaDto, Categoria.class));
        return ResponseEntity.ok().body(modelMapper.map(cat, CategoriaDto.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        //log.info("DELETE /categoria/{} - delete() called", id);
        categoriaService.delete(id);
        return ResponseEntity.noContent().build();
        //log.info("Deleted categoria id={}", id);
    }
}
