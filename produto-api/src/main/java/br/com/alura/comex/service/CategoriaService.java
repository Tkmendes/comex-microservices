package br.com.alura.comex.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.alura.comex.dto.DadosCadastrarCategoria;
import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.producer.CategoriaProducer;
import br.com.alura.comex.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaProducer categoriaProducer;

    public CategoriaService(CategoriaRepository categoriaRepository, CategoriaProducer categoriaProducer) {
        this.categoriaRepository = categoriaRepository;
        this.categoriaProducer = categoriaProducer;
    }

    public void cadastrarCategoria(DadosCadastrarCategoria dados) {
        String nomeCategoria = dados.nome().toUpperCase();

        categoriaRepository.findByNome(nomeCategoria).ifPresentOrElse(
                categoriaExistente -> {
                    // Lógica se a categoria já existe
                    if (categoriaExistente.isStatus()) {
                        throw new RuntimeException("Categoria já cadastrada");
                    } else {
                        throw new RuntimeException(
                                "Categoria já cadastrada e inativa, favor editar categoria existente");
                    }
                },
                () -> {
                    // Lógica se a categoria não existe: cria uma nova.
                    Categoria categoria = new Categoria();
                    categoria.setNome(nomeCategoria);
                    categoria.setStatus(true);
                    Categoria categoriaSalva = categoriaRepository.save(categoria);
                    categoriaProducer.enviaMensagem(categoriaSalva);
                });
    }

    public List<Categoria> listarTodasCategorias() {
        return categoriaRepository.findAll();
    }

}
