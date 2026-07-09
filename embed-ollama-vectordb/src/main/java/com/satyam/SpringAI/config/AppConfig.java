package com.satyam.SpringAI.config;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
//just need to change this when changing the vector db , other codes remain same
public class AppConfig {

    /**getting vector store*/
//    @Bean
//    public VectorStore vectorStore(@Qualifier("googleGenAiTextEmbedding") EmbeddingModel embeddingModel){
//        return SimpleVectorStore.builder(embeddingModel).build();
//    }

    @Bean
    public VectorStore vectorStore(
            JdbcTemplate jdbcTemplate,
            @Qualifier("googleGenAiTextEmbedding") EmbeddingModel embeddingModel
    ){
        return PgVectorStore.builder(jdbcTemplate,embeddingModel)
                .dimensions(1536)  //this is what database excepts
                .distanceType(PgVectorStore.PgDistanceType.COSINE_DISTANCE)
                .indexType(PgVectorStore.PgIndexType.HNSW)
        .build();


        /**
         User query
         │
         ▼
         Embedding Model
         │
         ▼
         1536-dimensional query vector
         │
         ▼
         PostgreSQL + pgvector
         │
         ├── Uses HNSW index to quickly locate candidate vectors
         │
         └── Uses cosine distance to rank those candidates
         │
         ▼
         Top-k most similar documents
         */
    }


    //making bean primary
    @Bean
    @Primary
    public EmbeddingModel getPrimaryEmbeddingModel(@Qualifier("googleGenAiTextEmbedding")EmbeddingModel embeddingModel){
        return embeddingModel;

    }

}
