package com.ragplatform.rag_backend.controller;

import com.ragplatform.rag_backend.dto.QueryRequest;
import com.ragplatform.rag_backend.dto.QueryResponse;
import com.ragplatform.rag_backend.service.QueryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/query")
public class QueryController {

    private final QueryService queryService;

    public QueryController(QueryService queryService) {
        this.queryService = queryService;
    }

    @PostMapping
    public QueryResponse query(@RequestBody QueryRequest request) throws Exception {
        return queryService.query(request.getQuestion(), request.getTopK());
    }
}
