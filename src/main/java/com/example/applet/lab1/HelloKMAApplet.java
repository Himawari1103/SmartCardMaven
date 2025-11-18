/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.applet.lab1;

//import com.example.utils.Utils;
import javacard.framework.APDU;
import javacard.framework.Applet;
import javacard.framework.ISO7816;
import javacard.framework.Util;

/**
 *
 * @author nhnquang
 */
public class HelloKMAApplet extends Applet {
    private static byte[] HELLO_KMA = {
        (byte) 'X', (byte) 'i', (byte) 'n', (byte) ' ',
        (byte) 'c', (byte) 'h', (byte) 'a', (byte) 'o',
        (byte) ',', (byte) ' ',
        (byte) 'K', (byte) 'M', (byte) 'A'
    };

    protected HelloKMAApplet() {
        register();
    }

    public static void install(byte[] bArray, short bOffset, byte bLength) {
        new HelloKMAApplet();
    }

    public void process(APDU apdu) {
        if (selectingApplet()) {
            return;
        }
        byte[] buffer = apdu.getBuffer();
        apdu.setIncomingAndReceive();
        short len = (short) HELLO_KMA.length;
        Util.arrayCopy(HELLO_KMA, (short) 0, buffer, ISO7816.OFFSET_CDATA, len);
        apdu.setOutgoingAndSend(ISO7816.OFFSET_CDATA, len);
    }
}
