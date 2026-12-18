package org.docksidestage.bizfw.basic.objanimal;

public class Frog extends Animal implements Leaper {
    @Override
    protected String getBarkWord() {
        return "kero kero";
    }

    @Override
    public String leap() {
        return "chapon...";
    }
}
