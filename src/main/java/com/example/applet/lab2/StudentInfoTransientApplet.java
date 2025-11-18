package com.example.applet.lab2;

import javacard.framework.*;

public class StudentInfoTransientApplet extends Applet {

    private static final byte INS_INPUT_INFO = (byte) 0x01;
    private static final byte INS_PRINT_ALL = (byte) 0x02;

    private byte[] allInfo;

    protected StudentInfoTransientApplet() {
        allInfo = JCSystem.makeTransientByteArray((short) 255, JCSystem.CLEAR_ON_DESELECT);
        register();
    }

    public static void install(byte[] bArray, short bOffset, byte bLength) {
        new StudentInfoTransientApplet();
    }

    public void process(APDU apdu) {
        if (selectingApplet()) {
            return;
        }

        byte[] buffer = apdu.getBuffer();
        byte ins = buffer[ISO7816.OFFSET_INS];

        switch (ins) {
            case INS_INPUT_INFO:
                inputStudentInfo(apdu, buffer);
                break;
            case INS_PRINT_ALL:
                sendAndClear(apdu, allInfo);
                clearAll();
                break;
            case (byte) 0x00:
                short len = JCSystem.getAvailableMemory(JCSystem.MEMORY_TYPE_PERSISTENT);
                buffer[0] = (byte) (len >> 8);
                buffer[1] = (byte) (len & 0x00FF);
                len = JCSystem.getAvailableMemory(JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT);
                buffer[2] = (byte) (len >> 8);
                buffer[3] = (byte) (len & 0x00FF);
                len = JCSystem.getAvailableMemory(JCSystem.MEMORY_TYPE_TRANSIENT_RESET);
                buffer[4] = (byte) (len >> 8);
                buffer[5] = (byte) (len & 0x00FF);
                apdu.setOutgoingAndSend((short) 0, (short) 6);
                break;

            default:
                ISOException.throwIt(ISO7816.SW_INS_NOT_SUPPORTED);
        }
    }

    private void inputStudentInfo(APDU apdu, byte[] buffer) {
        short len = apdu.setIncomingAndReceive();
        Util.arrayCopy(buffer, ISO7816.OFFSET_CDATA, allInfo, (short) 0, len);
    }

    private void sendAndClear(APDU apdu, byte[] data) {
        if (data == null) {
            ISOException.throwIt(ISO7816.SW_RECORD_NOT_FOUND);
        }

        byte[] buffer = apdu.getBuffer();
        apdu.setIncomingAndReceive();

        short len = (short) data.length;
        Util.arrayCopy(data, (short) 0, buffer, (short) 0, len);
        apdu.setOutgoingAndSend((short) 0, len);

        Util.arrayFillNonAtomic(data, (short) 0, len, (byte) 0x00);
    }

    private void clearAll() {
        clear(allInfo);
    }

    private void clear(byte[] arr) {
        if (arr != null) {
            Util.arrayFillNonAtomic(arr, (short) 0, (short) arr.length, (byte) 0x00);
        }
    }
}
