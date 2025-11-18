package com.example.applet.lab1;

import javacard.framework.*;

public class AreaApplet extends Applet {
    
    protected AreaApplet(){
        register();
    }

    public static void install(byte[] bArray, short bOffset, byte bLength) {
        new AreaApplet();
    }

    public void process(APDU apdu) {
        if (selectingApplet()) {
            return;
        }

        byte[] buffer = apdu.getBuffer();
        byte ins = buffer[ISO7816.OFFSET_INS];

        short len = apdu.setIncomingAndReceive();
        short result = 0;

        switch (ins) {
            case 0x01:
                if (len != 2) {
                    ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
                }
                short side = Util.getShort(buffer, ISO7816.OFFSET_CDATA);
                result = (short) (side * side);
                break;

            case 0x02:
                if (len != 4) {
                    ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
                }
                short length = Util.getShort(buffer, ISO7816.OFFSET_CDATA);
                short width = Util.getShort(buffer, (short) (ISO7816.OFFSET_CDATA + 2));
                result = (short) (length * width);
                break;

            default:
                ISOException.throwIt(ISO7816.SW_INS_NOT_SUPPORTED);
        }

        buffer[0] = (byte) (result >> 8);
        buffer[1] = (byte) (result & 0xFF);
        apdu.setOutgoing();
        apdu.setOutgoingLength((short) 2);
        apdu.sendBytes((short) 0, (short) 2);
    }

}
