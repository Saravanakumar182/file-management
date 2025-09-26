package com.example.demo;

import java.io.InputStream;

import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ExcelReaderService {

    @Autowired
    UserRepo userRepo;

    public void readExcel (MultipartFile file) throws Exception{
        
        try(InputStream is = file.getInputStream();
            Workbook workbook = WorkbookFactory.create(is)){
            
            Sheet sheet = workbook.getSheetAt(0);
            int i=0;
            for(Row row : sheet){
                User user  = new User();
                for(Cell cell : row){
                    switch(i){
                        case 0 -> user.setUsername(cell.getStringCellValue());
                        case 1 -> user.setEmail(cell.getStringCellValue());
                        case 2 -> user.setPassword(cell.getStringCellValue());
                        case 3 -> user.setStatus(cell.getStringCellValue());
                    }
                }
                
            }
        }
    }
}
