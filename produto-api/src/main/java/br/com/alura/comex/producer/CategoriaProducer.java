package br.com.alura.comex.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import br.com.alura.comex.model.Categoria;

@Component
public class CategoriaProducer {

    private static final Logger log = LoggerFactory.getLogger(CategoriaProducer.class);

    @Value("${comex.topics.categoria}")
    private String topico;

    private final KafkaTemplate<String, Categoria> kafkaTemplate;

    public CategoriaProducer(KafkaTemplate<String, Categoria> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void enviaMensagem(Categoria categoria) {
        var future = kafkaTemplate.send(topico, categoria.getNome(), categoria);
        future.whenComplete((resultado, ex) -> {
            if (ex == null) {
                log.info("Mensagem enviada com sucesso para o tópico {} com o offset {}",
                        resultado.getRecordMetadata().topic(), resultado.getRecordMetadata().offset());
            } else {
                log.error("Erro ao enviar mensagem para o tópico {}", topico, ex);
            }
        });
    }
}