package com.example.utils;

import javacard.framework.AID;

/**
 *
 * @author nhnquang
 */
public class MyApplet {

    private Class className;
    private AID aid;

    public MyApplet() {
    }

    public MyApplet(Class className, AID aid) {
        this.className = className;
        this.aid = aid;
    }

    public AID getAid() {
        return aid;
    }

    public void setAid(AID aid) {
        this.aid = aid;
    }

    public Class getClassName() {
        return className;
    }

    public void setClassName(Class className) {
        this.className = className;
    }
}
