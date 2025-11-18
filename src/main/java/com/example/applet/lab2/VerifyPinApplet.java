package com.example.applet.lab2;

import javacard.framework.*;

public class VerifyPinApplet extends Applet {

    private final static byte INS_VERIFY = (byte) 0x01;
    private final static byte INS_CHECK_COUNTER = (byte) 0x02;

    private byte wrongTryCounter;
    private final byte[] PIN = {'1', '1', '1', '1'};

    private final byte SW1_VERIFY_PIN = (byte) 0x63;
    private byte SW2_VERIFY_PIN = (byte) 0x00;
    private final byte[] MSG_CORRECT_PIN = {(byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF};

    protected VerifyPinApplet() {
        wrongTryCounter = 0;
        register();
    }

    public static void install(byte[] bArray, short bOffset, byte bLength) {
        new VerifyPinApplet();
    }

    public void process(APDU apdu) {
        if (selectingApplet()) {
            return;
        }

        byte[] buf = apdu.getBuffer();

        switch (buf[ISO7816.OFFSET_INS]) {
            case (byte) INS_VERIFY:
                short len = apdu.setIncomingAndReceive();
                if (len != 4) {
                    wrongTryCounter++;
                    SW2_VERIFY_PIN++;
                    ISOException.throwIt((short) 0x63FF);
                }
                if (!checkPin(buf, ISO7816.OFFSET_CDATA)) {
                    wrongTryCounter++;
                    SW2_VERIFY_PIN++;
                    short errCode = (short) (SW1_VERIFY_PIN * 16 * 16 + SW2_VERIFY_PIN);
                    ISOException.throwIt((short) errCode);
                } else {
                    wrongTryCounter = 0;
                    SW2_VERIFY_PIN = 0x00;
                    sendData(apdu, MSG_CORRECT_PIN);
                }

                break;
            case (byte) INS_CHECK_COUNTER:
                byte msg[] = {wrongTryCounter};
                sendData(apdu, msg);
                break;
            default:
                ISOException.throwIt(ISO7816.SW_INS_NOT_SUPPORTED);
        }
    }

    private boolean checkPin(byte[] buffer, short offset) {
        for (byte i = 0; i < PIN.length; i++) {
            if (buffer[(short) (offset + i)] != PIN[i]) {
                return false;
            }
        }
        return true;
    }

    private void sendData(APDU apdu, byte[] data) {
        if (data == null) {
            ISOException.throwIt(ISO7816.SW_RECORD_NOT_FOUND);
        }
        // apdu.setIncomingAndReceive();
        byte[] buffer = apdu.getBuffer();
        short len = (short) data.length;
        Util.arrayCopy(data, (short) 0, buffer, (short) 0, len);
        apdu.setOutgoingAndSend((short) 0, len);
    }
}
