package com.example.temp;

///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package com.example.client;
//
///**
// *
// * @author nhnquang
// */
//import com.example.applet.helloworldapplet.HelloWorldApplet;
//import com.licel.jcardsim.base.Simulator;
//import com.licel.jcardsim.smartcardio.CardSimulator;
//import com.licel.jcardsim.smartcardio.CardTerminalSimulator;
//import com.licel.jcardsim.utils.AIDUtil;
//import javacard.framework.AID;
//
//import javax.smartcardio.*;
//
//public class HelloWorldAppletClient {
//
//    public static void main(String[] args) throws Exception {
//        // Create simulator
//        CardSimulator simulator = new CardSimulator();
//
//        // Install HelloWorldApplet
//        AID appletAID = AIDUtil.create("A0000000010101");
//        simulator.installApplet(appletAID, HelloWorldApplet.class);
//        
//        CardTerminal terminal = CardTerminalSimulator.terminal(simulator);
//        Card card = terminal.connect("T=1");
//        CardChannel channel = card.getBasicChannel();
//        
//        // Test data
//        byte[] testData = "Hello JC".getBytes();
//
//        // --- Test AES encryption ---
//        byte[] encrypted = sendApdu(channel, (byte) 0x10, testData);
//        System.out.println("Encrypted (AES) : " + bytesToHex(encrypted));
//
//        // --- Test RSA signing ---
//        byte[] signature = sendApdu(channel, (byte) 0x11, testData);
//        System.out.println("Signature (RSA) : " + bytesToHex(signature));
//    }
//
//    private static byte[] sendApdu(CardChannel channel, byte ins, byte[] data) throws CardException {
//        // Build APDU
//        CommandAPDU command = new CommandAPDU(
//                0x00, // CLA
//                ins, // INS
//                0x00, // P1
//                0x00, // P2
//                data // Data
//        );
//
//        // Send APDU
//        ResponseAPDU response = channel.transmit(command);
//
//        // Get response bytes
//        byte[] resp = response.getData();
//        return resp;
//    }
//
//    private static String bytesToHex(byte[] bytes) {
//        StringBuilder sb = new StringBuilder();
//        for (byte b : bytes) {
//            sb.append(String.format("%02X", b));
//        }
//        return sb.toString();
//    }
//}
