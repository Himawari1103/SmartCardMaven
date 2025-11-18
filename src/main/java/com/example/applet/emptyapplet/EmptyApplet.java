/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.applet.emptyapplet;

import javacard.framework.APDU;
import javacard.framework.Applet;
import javacard.framework.ISOException;

/**
 *
 * @author nhnquang
 */
public class EmptyApplet extends Applet {

    protected EmptyApplet() {
        register();
    }

    public static void install(byte[] bArray, short bOffset, byte bLength) {
        new EmptyApplet();
    }

    @Override
    public void process(APDU apdu) throws ISOException {
        if (selectingApplet()) {
            return;
        }
    }

}
