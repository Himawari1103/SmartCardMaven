/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.applet.lab1;

import javacard.framework.APDU;
import javacard.framework.Applet;
import javacard.framework.ISO7816;
import javacard.framework.ISOException;
import javacard.framework.Util;

/**
 *
 * @author nhnquang
 */
public class PrintInfoApplet extends Applet {

    public static byte[] name = {
        (byte) 'N', (byte) 'g', (byte) 'u', (byte) 'y', (byte) 'e', (byte) 'n', (byte) ' ',
        (byte) 'H', (byte) 'u', (byte) 'u', (byte) ' ',
        (byte) 'N', (byte) 'h', (byte) 'a', (byte) 't', (byte) ' ',
        (byte) 'Q', (byte) 'u', (byte) 'a', (byte) 'n', (byte) 'g'
    };
    public static byte[] birthday = {(byte) '0', (byte) '1', (byte) '-', (byte) '1', (byte) '0', (byte) '-', (byte) '2', (byte) '0', (byte) '0', (byte) '3'};

    public PrintInfoApplet() {
        register();
    }

    public static void install(byte[] bArray, short bOffset, byte bLength) {
        new PrintInfoApplet();
    }

    @Override
    public void process(APDU apdu) throws ISOException {
        if (selectingApplet()) {
            return;
        }

        byte[] buffer = apdu.getBuffer();
        byte ins = buffer[ISO7816.OFFSET_INS];
        apdu.setIncomingAndReceive();
        switch (ins) {
            case 0x01:
                sendName(apdu, buffer);
                break;
            case 0x02:
                sendBirthday(apdu, buffer);
                break;
            case 0x03:
                sendAll(apdu, buffer);
                break;
            default:
                ISOException.throwIt(ISO7816.SW_INS_NOT_SUPPORTED);
        }
    }

    private void sendName(APDU apdu, byte[] buffer) {
        short dataLen = (short) name.length;
        Util.arrayCopy(name, (short) 0, buffer, ISO7816.OFFSET_CDATA, dataLen);
        apdu.setOutgoingAndSend(ISO7816.OFFSET_CDATA, dataLen);
    }

    private void sendBirthday(APDU apdu, byte[] buffer) {
        short dataLen = (short) birthday.length;
        Util.arrayCopy(birthday, (short) 0, buffer, ISO7816.OFFSET_CDATA, dataLen);
        apdu.setOutgoingAndSend(ISO7816.OFFSET_CDATA, dataLen);
    }

    private void sendAll(APDU apdu, byte[] buffer) {
        short nameLen = (short) name.length;
        short birthdayLen = (short) birthday.length;
        Util.arrayCopy(name, (short) 0, buffer, ISO7816.OFFSET_CDATA, nameLen);
        Util.arrayCopy(new byte[]{';'}, (short) 0, buffer, (short)(ISO7816.OFFSET_CDATA + nameLen), (short)1);
//        buffer[ISO7816.OFFSET_CDATA + nameLen] = (byte)';';
        Util.arrayCopy(birthday, (short) 0, buffer, (short)(ISO7816.OFFSET_CDATA + nameLen + 1), birthdayLen);
        apdu.setOutgoingAndSend(ISO7816.OFFSET_CDATA, (short)(nameLen + birthdayLen + 1));
    }
}
