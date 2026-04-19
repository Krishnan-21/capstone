package com.aibootcamp.capstone.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class DocumentUploadService {

    private final VectorStore vectorStore;
    private final TokenTextSplitter tokenTextSplitter;


    private static final Logger logger = LoggerFactory.getLogger(DocumentUploadService.class);

    public ResponseEntity<String> uploadInstructions(MultipartFile file) {
        try{
            if(file.isEmpty()) {
                return ResponseEntity.badRequest().body("File is empty");
            }

            int chunkCount = processDocument(file);
            return ResponseEntity.ok("Successfully uploaded instructions with " + chunkCount + " chunks");

        }catch (Exception e) {
            logger.error("Error uploading instructions: ", e);
            return ResponseEntity.status(500).body("Error uploading instructions");
        }
    }


    /**
     * Process a document file: load, chunk, and store in vector database
     */
    public int processDocument(MultipartFile file) throws IOException {
        // Step 1: Load the document
        List<Document> documents = new ArrayList<>(loadDocument(file));

        // Step 2: Add metadata to documents
        String parentDocId = UUID.randomUUID().toString();
        for (int i = 0; i < documents.size(); i++) {
            Document doc = documents.get(i);
            Map<String, Object> metadata = new HashMap<>(doc.getMetadata());
            metadata.put("filename", file.getOriginalFilename());
            metadata.put("upload_timestamp", LocalDateTime.now().toString());
            metadata.put("page_number", i + 1);
            metadata.put("source", file.getOriginalFilename());
            metadata.put("parent_document_id", parentDocId);

            String text = doc.getText() != null ? doc.getText() : "";
            documents.set(i, new Document(text, metadata));
        }

        // Step 3: Chunk the documents
        List<Document> chunks = chunkDocuments(documents, file.getOriginalFilename(), parentDocId);

        // Step 4: Store in vector database
        storeDocuments(chunks);

        return chunks.size();
    }

    /**
     * Load document using appropriate reader based on file type
     */
    private List<Document> loadDocument(MultipartFile file) throws IOException {
        ByteArrayResource resource = new ByteArrayResource(file.getBytes()) {
            @Override
            public String getFilename() {
                return file.getOriginalFilename();
            }
        };

        String contentType = file.getContentType();
        String filename = file.getOriginalFilename();

        // Use PDF reader for PDF files
        if ("application/pdf".equals(contentType) ||
                (filename != null && filename.toLowerCase().endsWith(".pdf"))) {
            PagePdfDocumentReader pdfReader = new PagePdfDocumentReader(resource);
            return pdfReader.get();
        }

        // Use Tika reader for other formats (DOCX, TXT, etc.)
        TikaDocumentReader tikaReader = new TikaDocumentReader(resource);
        return tikaReader.get();
    }

    /**
     * Chunk documents using TokenTextSplitter
     */
    private List<Document> chunkDocuments(List<Document> documents, String filename, String parentDocId) {
        List<Document> chunks = new ArrayList<>(tokenTextSplitter.apply(documents));

        // Add chunk-specific metadata
        for (int i = 0; i < chunks.size(); i++) {
            Document chunk = chunks.get(i);
            Map<String, Object> metadata = new HashMap<>(chunk.getMetadata());
            metadata.put("chunk_index", i);
            metadata.put("total_chunks", chunks.size());
            metadata.put("parent_document_id", parentDocId);

            String text = chunk.getText() != null ? chunk.getText() : "";
            chunks.set(i, new Document(text, metadata));
        }

        return chunks;
    }

    /**
     * Store documents in vector database
     */
    private void storeDocuments(List<Document> documents) {
        vectorStore.add(documents);
    }


}
