package com.ragplatform.rag_backend.service.impl;

import com.google.protobuf.Struct;
import com.ragplatform.rag_backend.service.PineconeService;
import io.pinecone.clients.Pinecone;
import io.pinecone.clients.Index;
import io.pinecone.proto.QueryRequest;
import io.pinecone.proto.QueryResponse;
import io.pinecone.proto.UpsertResponse;
import io.pinecone.proto.Vector;
import io.pinecone.unsigned_indices_model.QueryResponseWithUnsignedIndices;
import io.pinecone.unsigned_indices_model.ScoredVectorWithUnsignedIndices;
//import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.protobuf.Struct;
import com.google.protobuf.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class PineconeServiceImpl implements PineconeService {

    private final Pinecone pineconeClient;
    private final String indexName;

    public PineconeServiceImpl(
            @org.springframework.beans.factory.annotation.Value("${pinecone.api.key}") String apiKey,
            @org.springframework.beans.factory.annotation.Value("${pinecone.index.name}") String indexName
    ) {
        this.pineconeClient = new Pinecone.Builder(apiKey).build();
        this.indexName = indexName;
    }

    @Override
    public void upsertVectors(String namespace, List<List<Float>> vectors, List<String> chunkTexts, Long documentId) {
        Index index = pineconeClient.getIndexConnection(indexName);

        // Upsert each vector with ID and values
        for (int i = 0; i < vectors.size(); i++) {
            String id = "doc_" + documentId + "_chunk_" + i;
            List<Float> vals = vectors.get(i);

            // Create metadata map
//            Map<String, Object> metadata = Map.of(
//                    "text", chunkTexts.get(i),
//                    "documentId", documentId
//            );

            Struct metadata = Struct.newBuilder()
                    .putFields("text", Value.newBuilder().setStringValue(chunkTexts.get(i)).build())
                    .putFields("documentId", Value.newBuilder().setNumberValue(documentId).build())
                    .build();

            UpsertResponse response = index.upsert(id, vals, null, null, metadata, namespace);
            System.out.println("Upserted vector " + id + ": " + response.getUpsertedCount() + " count");
        }
    }

//    @Override
//    public List<String> query(List<Float> vector, int topK) {
//        Index index = pineconeClient.getIndexConnection(indexName);
//
//        // Set the namespace you used when upserting vectors
//        // String namespace = "my_docs"; // replace with your namespace
//
//        // Empty filter (can later add filters if needed)
//        Struct filter = Struct.newBuilder().build();
//
//        // Query Pinecone
//        QueryResponseWithUnsignedIndices response = index.query(
//                topK,
//                vector,
//                null,   // sparseIndices
//                null,   // sparseValues
//                null,   // id
//                null,
//                filter,
//                false,  // includeValues
//                true    // includeMetadata
//        );
//
//        List<String> chunks = new ArrayList<>();
//        for (ScoredVectorWithUnsignedIndices match : response.getMatchesList()) {
//            String text = "";
//            if (match.getMetadata().getFieldsMap().containsKey("text")) {
//                text = match.getMetadata().getFieldsMap().get("text").getStringValue();
//            }
//            chunks.add(text);
//        }
//
//        return chunks;
//    }


    @Override
    public List<String> query(List<Float> vector, int topK) {
        Index index = pineconeClient.getIndexConnection(indexName);

        // Empty filter
        Struct filter = Struct.newBuilder().build();

        QueryResponseWithUnsignedIndices response = index.query(topK,
                vector,
                null,   // sparseIndices
                null,   // sparseValues
                null,   // id
                "default",
                filter,
                false,  // includeValues
                true    // includeMetadata);
        );

        List<String> chunks = new ArrayList<>();
        for (ScoredVectorWithUnsignedIndices match : response.getMatchesList()) {
            String text = "";
            if (match.getMetadata().getFieldsMap().containsKey("text")) {
                text = match.getMetadata().getFieldsMap().get("text").getStringValue();
            }
            chunks.add(text);
        }

        return chunks;
    }

//    @Override
//    public List<String> query(List<Float> vector, int topK) {
//        Index index = pineconeClient.getIndexConnection(indexName);
//
//        QueryResponse response = index.query(vector, topK);
//
//        List<String> chunks = new ArrayList<>();
//        for (Vector match : response.getMatchesList()) {
//            String text = match.getMetadataMap().getOrDefault("text", "");
//            chunks.add(text);
//        }
//        return chunks;
//    }
}
