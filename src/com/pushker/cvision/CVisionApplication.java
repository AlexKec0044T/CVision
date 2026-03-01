package com.pushker.cvision;

import com.pushker.cvision.controller.ResumeController;

public class CVisionApplication {

    public static void main(String[] args) {
        ResumeController controller = new ResumeController();
        controller.start();
    }
}