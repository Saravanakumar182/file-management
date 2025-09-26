package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class Controller {

    @Autowired
    ExcelReaderService readerService;

    @Autowired
    JSONtoXMLService jsoNtoXMLService;

    @PostMapping(value = "/excel" , consumes = "multipart/formdata")
    public void ExcelReader(@RequestParam("file") MultipartFile file) throws Exception {
        readerService.readExcel(file);
    }

    @PostMapping("/jtx")
    public String jsontoxml(@RequestBody String entity) throws Exception {
        return jsoNtoXMLService.convert(entity);
    }
}