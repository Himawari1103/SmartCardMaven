package com.example.applet.lab1;

import javacard.framework.*;

public class StudentInfoApplet extends Applet {

    private static final byte INS_INPUT_INFO = (byte) 0x01;
    private static final byte INS_PRINT_ID = (byte) 0x02;
    private static final byte INS_PRINT_NAME = (byte) 0x03;
    private static final byte INS_PRINT_BIRTH = (byte) 0x04;
    private static final byte INS_PRINT_HOME = (byte) 0x05;
    private static final byte INS_PRINT_ALL = (byte) 0x06;

    private byte[] studentID;
    private byte[] studentName;
    private byte[] birthday;
    private byte[] hometown;

    private byte[] allInfo;
    
    protected StudentInfoApplet(){
        register();
    }

    public static void install(byte[] bArray, short bOffset, byte bLength) {
        new StudentInfoApplet();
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
            case INS_PRINT_ID:
                sendData(apdu, studentID);
                break;
            case INS_PRINT_NAME:
                sendData(apdu, studentName);
                break;
            case INS_PRINT_BIRTH:
                sendData(apdu, birthday);
                break;
            case INS_PRINT_HOME:
                sendData(apdu, hometown);
                break;
            case INS_PRINT_ALL:
                sendData(apdu, allInfo);
                break;
            default:
                ISOException.throwIt(ISO7816.SW_INS_NOT_SUPPORTED);
        }
    }

    private void inputStudentInfo(APDU apdu, byte[] buffer) {
        short len = apdu.setIncomingAndReceive();
        allInfo = new byte[len];
        Util.arrayCopy(buffer, ISO7816.OFFSET_CDATA, allInfo, (short) 0, len);

        short start = 0;
        short part = 0;
        for (short i = 0; i < len; i++) {
            if (allInfo[i] == (byte) ';' || i == (short) (len - 1)) {
                short end = (i == (short) (len - 1)) ? (short) (i + 1) : i;
                short segmentLen = (short) (end - start);
                byte[] partData = new byte[segmentLen];
                Util.arrayCopy(allInfo, start, partData, (short) 0, segmentLen);

                switch (part) {
                    case 0:
                        studentID = partData;
                        break;
                    case 1:
                        studentName = partData;
                        break;
                    case 2:
                        birthday = partData;
                        break;
                    case 3:
                        hometown = partData;
                        break;
                }

                part++;
                start = (short) (i + 1);
            }
        }
    }

    private void sendData(APDU apdu, byte[] data) {
        if (data == null) {
            ISOException.throwIt(ISO7816.SW_RECORD_NOT_FOUND);
        }
        apdu.setIncomingAndReceive();
        byte[] buffer = apdu.getBuffer();
        short len = (short) data.length;
        Util.arrayCopy(data, (short) 0, buffer, (short) 0, len);
        apdu.setOutgoingAndSend((short) 0, len);
    }

}
