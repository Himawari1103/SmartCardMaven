//package com.example.applet.lab2;
//
//import javacard.framework.*;
//
//public class Applet1 extends Applet {
//
//    private static byte[] buffer, buffer1, buffer2;
//    private byte x;
//    final static byte INS_SEND = (byte) 0x00;
//    final static byte INS_UPDATE = (byte) 0x01;
//
//    public static void install(byte[] bArray, short bOffset, byte bLength) {
//        new Applet1().register(bArray, (short) (bOffset + 1), bArray[bOffset]);
//        buffer = new byte[2];
//        buffer1 = JCSystem.makeTransientByteArray((short) 2, JCSystem.CLEAR_ON_DESELECT);
//        buffer2 = JCSystem.makeTransientByteArray((short) 2, JCSystem.CLEAR_ON_RESET);
//    }
//
//    public void process(APDU apdu) {
//        if (selectingApplet()) {
//            return;
//        }
//
//        byte[] buf = apdu.getBuffer();
//        apdu.setIncomingAndReceive();
//        switch (buf[ISO7816.OFFSET_INS]) {
//            case INS_SEND:
//                //gui gia tri cac doi tuong va bien len may chu 
//                short le = apdu.setOutgoing();
//                apdu.setOutgoingLength((short) 7);
//                buf[0] = x;
//                apdu.sendBytes((short) 0, (short) 1);
//                apdu.sendBytesLong(buffer, (short) 0, (short) 2);
//                apdu.sendBytesLong(buffer1, (short) 0, (short) 2);
//                apdu.sendBytesLong(buffer2, (short) 0, (short) 2);
//                break;
//            case INS_UPDATE:
//                //cap nhat gia tri cho cac doi tuong va bien 
//                x = 9;
//                buffer[0] = 0x01;
//                buffer[1] = 0x02;
//                buffer1[0] = 0x03;
//                buffer1[1] = 0x04;
//                buffer2[0] = 0x05;
//                buffer2[1] = 0x06;
//                break;
//            case (byte) 0x02:
//                short len = JCSystem.getAvailableMemory(JCSystem.MEMORY_TYPE_PERSISTENT);
//                buf[0] = (byte) (len >> 8);
//                buf[1] = (byte) (len & 0x00FF);
//                len = JCSystem.getAvailableMemory(JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT);
//                buf[2] = (byte) (len >> 8);
//                buf[3] = (byte) (len & 0x00FF);
//                len = JCSystem.getAvailableMemory(JCSystem.MEMORY_TYPE_TRANSIENT_RESET);
//                buf[4] = (byte) (len >> 8);
//                buf[5] = (byte) (len & 0x00FF);
//                apdu.setOutgoingAndSend((short) 0, (short) 6);
//                break;
//
//            default:
//                ISOException.throwIt(ISO7816.SW_INS_NOT_SUPPORTED);
//        }
//    }
//}
