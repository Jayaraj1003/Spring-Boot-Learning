package com.studentmanagement.loose_coupling;

import org.springframework.stereotype.Component;

@Component
public class Pen implements Writer {
    @Override
    public void write() {
        System.out.println("writing by Pen");
    }
}
