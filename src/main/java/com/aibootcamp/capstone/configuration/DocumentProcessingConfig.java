package com.aibootcamp.capstone.configuration;

import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DocumentProcessingConfig {
    @Value("${document.processing.chunk-size:800}")
    private int chunkSize;

    @Value("${document.processing.chunk-overlap:100}")
    private int chunkOverlap;

    @Bean
    public TokenTextSplitter tokenTextSplitter() {
        return TokenTextSplitter.builder()
                .withChunkSize(chunkSize)
                .withMinChunkSizeChars(100)
                .withMinChunkLengthToEmbed(50)
                .withMaxNumChunks(1000)
                .withKeepSeparator(true)
                .build();
    }
}
