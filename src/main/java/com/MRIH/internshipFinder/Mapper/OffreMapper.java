package com.MRIH.internshipFinder.Mapper;

import com.MRIH.internshipFinder.Model.Offre;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class OffreMapper {
    private final ObjectMapper objectMapper;

    public OffreMapper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public List<Offre> mapJsonToOffres(String json) throws JsonProcessingException {
        CollectionType listType = objectMapper.getTypeFactory()
                .constructCollectionType(List.class, Offre.class);
        return objectMapper.readValue(json, listType);
    }
}
