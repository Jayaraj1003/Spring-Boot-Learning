package com.studentmanagement.loose_coupling;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Student {
    @Autowired
    @Qualifier("sketch")
    private Writer writer;

    void writeExam(){
        writer.write();
    }
}
