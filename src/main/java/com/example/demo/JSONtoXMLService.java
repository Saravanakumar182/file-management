package com.example.demo;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

@Service
public class JSONtoXMLService {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final XmlMapper xmlMapper = new XmlMapper();

    public String convert (String json) throws Exception{

        Object obj = objectMapper.readValue(json, Object.class);

        return xmlMapper.writeValueAsString(obj);
    }
}
