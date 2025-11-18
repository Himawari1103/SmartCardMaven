package com.example.client.lab;

/**
 *
 * @author nhnquang
 */
import com.example.applet.emptyapplet.EmptyApplet;
import com.example.applet.lab1.AreaApplet;
import com.example.applet.lab1.HelloKMAApplet;
import com.example.applet.lab1.PrintInfoApplet;
import com.example.applet.lab1.StudentInfoApplet;
import com.example.applet.lab2.Applet1;
import com.example.applet.lab2.StudentInfoTransientApplet;
import com.example.applet.lab2.VerifyPinApplet;
import com.example.utils.MyApplet;
import com.example.utils.Utils;
import com.licel.jcardsim.smartcardio.CardSimulator;
import com.licel.jcardsim.smartcardio.CardTerminalSimulator;
import com.licel.jcardsim.utils.AIDUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javacard.framework.AID;
import javax.smartcardio.Card;
import javax.smartcardio.CardChannel;
import javax.smartcardio.CardException;
import javax.smartcardio.CardTerminal;
import javax.smartcardio.CommandAPDU;
import javax.smartcardio.ResponseAPDU;

/**
 *
 * @author nhnquang
 */
public class Main {

    public static void main(String[] args) {
        try {
            List<MyApplet> myApplets = new ArrayList<>();
            myApplets.add(new MyApplet(EmptyApplet.class, AIDUtil.create("A0000000000101")));
            myApplets.add(new MyApplet(HelloKMAApplet.class, AIDUtil.create("A0000000010101")));
            myApplets.add(new MyApplet(PrintInfoApplet.class, AIDUtil.create("A0000000010102")));
            myApplets.add(new MyApplet(AreaApplet.class, AIDUtil.create("A0000000010103")));
            myApplets.add(new MyApplet(StudentInfoApplet.class, AIDUtil.create("A0000000010104")));

            myApplets.add(new MyApplet(Applet1.class, AIDUtil.create("A0000000020101")));
            myApplets.add(new MyApplet(VerifyPinApplet.class, AIDUtil.create("A0000000020102")));
            myApplets.add(new MyApplet(StudentInfoTransientApplet.class, AIDUtil.create("A0000000020103")));

            // create simulator
            CardSimulator cardSimulator = new CardSimulator();

            // install applet
            for (MyApplet myApplet : myApplets) {
                cardSimulator.installApplet(myApplet.getAid(), myApplet.getClassName());
            }
//            
//            for (int i = 0; i < 5; i++) {
//                MyApplet myApplet = myApplets.get(i);
//                cardSimulator.installApplet(myApplet.getAid(), myApplet.getClassName());
//            }
//            cardSimulator.installApplet(myApplets.get(5).getAid(), myApplets.get(5).getClassName());
//            cardSimulator.installApplet(myApplets.get(6).getAid(), myApplets.get(6).getClassName());
//            cardSimulator.installApplet(myApplets.get(7).getAid(), myApplets.get(7).getClassName());
//            cardSimulator.installApplet(myApplets.get(8).getAid(), myApplets.get(8).getClassName());

            // set default applet is the first
            setDefaultApplet(cardSimulator, myApplets.get(0));

            CardTerminal cardTerminal = CardTerminalSimulator.terminal(cardSimulator);
            Card card = cardTerminal.connect("*");
            CardChannel cardChannel = card.getBasicChannel();

//            List<CommandAPDU> listCommandAPDUs = new ArrayList<>();
//            listCommandAPDUs.add(new CommandAPDU(0x00, 0xA4, 0x04, 0x00));
//            listCommandAPDUs.add(new CommandAPDU(0x00, 0xA4, 0x04, 0x00));
//            listCommandAPDUs.add(new CommandAPDU(0x00, 0xA4, 0x04, 0x00));
            Scanner sc = new Scanner(System.in);
            List<String> listCommands = new ArrayList<>();
            listCommands.add("help");
            listCommands.add("select");
            listCommands.add("deselect");
            listCommands.add("send");
            listCommands.add("script");
            listCommands.add("reset");

            CommandAPDU commandAPDU = null;
            ResponseAPDU responseAPDU = null;
            while (true) {
                String command = sc.nextLine();
                String[] splitCommand = command.split(" ");
                String commandHeader = splitCommand[0];
                if (!listCommands.contains(commandHeader)) {
                    System.out.println("This command is not supported.\nPlease use \"help\" to show all command.");
                    continue;
                }
                if (commandHeader.equalsIgnoreCase(listCommands.get(0))) {//help
                    String desc = "";

                    for (String listCommand : listCommands) {
                        if (listCommand.equals("select")) {
                            desc = "<aid>";
                        } else if (listCommand.equals("send")) {
                            desc = "<apdu>";
                        } else if (listCommand.equals("script")) {
                            desc = "<index>";
                        } else {
                            desc = "";
                        }
                        System.out.println("-" + listCommand + " " + desc);
                    }
                }

                if (commandHeader.equalsIgnoreCase(listCommands.get(1))) {//select
                    if (splitCommand.length != 2) {
                        System.out.println("This command requires 2 parameters.\nPlease try again.");
                        continue;
                    }
                    if (splitCommand[1].length() % 2 != 0) {
                        System.out.println("AID length must be divisible by 2, less than 32 and greater than.\nPlease try again.");
                        continue;
                    }
                    byte[] aidSelected = Utils.hexStringToBytes(splitCommand[1]);
                    commandAPDU = new CommandAPDU(0x00, 0xA4, 0x04, 0x00, aidSelected);
                    sendApdu(responseAPDU, commandAPDU, cardChannel);
                }
                if (commandHeader.equalsIgnoreCase(listCommands.get(2))) {//deselect
                    byte[] aidSelected = Utils.hexStringToBytes("A0000000000101");
                    commandAPDU = new CommandAPDU(0x00, 0xA4, 0x04, 0x00, aidSelected);
                    sendApdu(responseAPDU, commandAPDU, cardChannel);
                }
                if (commandHeader.equalsIgnoreCase(listCommands.get(3))) {//send
                    if (splitCommand.length != 2) {
                        System.out.println("This command requires 2 parameters.\nPlease try again.");
                        continue;
                    }
                    if (splitCommand[1].length() % 2 != 0) {
                        System.out.println("APDU length must be divisible by 2\nPlease try again.");
                        continue;
                    }
                    commandAPDU = new CommandAPDU(Utils.hexStringToBytes(splitCommand[1]));
                    sendApdu(responseAPDU, commandAPDU, cardChannel);
                }
                if (commandHeader.equalsIgnoreCase(listCommands.get(4))) {//script
                    if (splitCommand.length != 2) {
                        System.out.println("This command requires 2 parameters.\nPlease try again.");
                        continue;
                    }

                    if (splitCommand[1].equals("1")) {
                        System.out.println("********************TH1********************");
                        script1(cardSimulator, responseAPDU, commandAPDU, cardChannel);
                    }
                    if (splitCommand[1].equals("2")) {
                        System.out.println("********************TH2********************");
                        script2(cardSimulator, responseAPDU, commandAPDU, cardChannel);
                    }
                }
                if (commandHeader.equalsIgnoreCase(listCommands.get(5))) {//reset
                    cardSimulator.reset();
                }
            }

        } catch (CardException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static void setDefaultApplet(CardSimulator cardSimulator, MyApplet myApplet) {
        cardSimulator.selectApplet(myApplet.getAid());
    }

    public static void sendApdu(ResponseAPDU responseAPDU, CommandAPDU commandAPDU, CardChannel cardChannel) throws CardException {
        responseAPDU = cardChannel.transmit(commandAPDU);
        System.out.println(">>>> C-APDU: " + Utils.bytesToHex(commandAPDU.getBytes()));
        System.out.println("<< SW: " + String.format("%04X", responseAPDU.getSW()) + "\n<< R-APDU: " + Utils.bytesToHex(responseAPDU.getBytes()));
        System.out.println("<< Decoded: " + Utils.bytesToString(responseAPDU.getData()));
    }

    public static void script1(CardSimulator cardSimulator, ResponseAPDU responseAPDU, CommandAPDU commandAPDU, CardChannel cardChannel) throws CardException {
        String commandString = null;
        System.out.println("====================bai1====================");
        List<String> listCommands1 = new ArrayList<>();
        listCommands1.add("00000000");
        cardSimulator.selectApplet(AIDUtil.create("A0000000010101"));
        for (int i = 0; i < listCommands1.size(); i++) {
            System.out.println("-----apdu " + (i + 1) + "-----");
            commandString = listCommands1.get(i);
            commandAPDU = new CommandAPDU(Utils.hexStringToBytes(commandString));
            responseAPDU = cardChannel.transmit(commandAPDU);
            System.out.println(">>>> C-APDU: " + Utils.bytesToHex(commandAPDU.getBytes()));
            System.out.println("<< SW: " + String.format("%04X", responseAPDU.getSW()));
            System.out.println("<< R-APDU: " + Utils.bytesToHex(responseAPDU.getBytes()));
            System.out.println("<< Decoded: " + Utils.bytesToString(responseAPDU.getData()));
        }

        System.out.println("====================bai2====================");
        List<String> listCommands2 = new ArrayList<>();
        listCommands2.add("00010000");
        listCommands2.add("00020000");
        listCommands2.add("00030000");
        cardSimulator.selectApplet(AIDUtil.create("A0000000010102"));
        for (int i = 0; i < listCommands2.size(); i++) {
            System.out.println("-----apdu " + (i + 1) + "-----");
            commandString = listCommands2.get(i);
            commandAPDU = new CommandAPDU(Utils.hexStringToBytes(commandString));
            responseAPDU = cardChannel.transmit(commandAPDU);
            System.out.println(">>>> C-APDU: " + Utils.bytesToHex(commandAPDU.getBytes()));
            System.out.println("<< SW: " + String.format("%04X", responseAPDU.getSW()));
            System.out.println("<< R-APDU: " + Utils.bytesToHex(responseAPDU.getBytes()));
            System.out.println("<< Decoded: " + Utils.bytesToString(responseAPDU.getData()));
        }

        System.out.println("====================bai3====================");
        List<String> listCommands3 = new ArrayList<>();
        listCommands3.add("00010000020004");
        listCommands3.add("000200000400080004");
        cardSimulator.selectApplet(AIDUtil.create("A0000000010103"));
        for (int i = 0; i < listCommands3.size(); i++) {
            System.out.println("-----apdu " + (i + 1) + "-----");
            commandString = listCommands3.get(i);
            commandAPDU = new CommandAPDU(Utils.hexStringToBytes(commandString));
            responseAPDU = cardChannel.transmit(commandAPDU);
            System.out.println(">>>> C-APDU: " + Utils.bytesToHex(commandAPDU.getBytes()));
            System.out.println("<< SW: " + String.format("%04X", responseAPDU.getSW()));
            System.out.println("<< R-APDU: " + Utils.bytesToHex(responseAPDU.getBytes()));
            System.out.println("<< Decoded: " + Utils.bytesToDecString(responseAPDU.getData()));
        }

        System.out.println("====================bai4====================");
        List<String> listCommands4 = new ArrayList<>();
        String info = "CT060431;Nguyen Huu Nhat Quang;01-10-2003;Ha Noi";
        int hexStringLen = info.length();
        String hexString = Integer.toHexString(hexStringLen) + Utils.bytesToHexNonSpace(Utils.stringToBytes(info));
        listCommands4.add("00010000" + hexString);
        listCommands4.add("00020000");
        listCommands4.add("00030000");
        listCommands4.add("00040000");
        listCommands4.add("00050000");
        listCommands4.add("00060000");
        cardSimulator.selectApplet(AIDUtil.create("A0000000010104"));
        for (int i = 0; i < listCommands4.size(); i++) {
            System.out.println("-----apdu " + (i + 1) + "-----");
            commandString = listCommands4.get(i);
            commandAPDU = new CommandAPDU(Utils.hexStringToBytes(commandString));
            responseAPDU = cardChannel.transmit(commandAPDU);
            System.out.println(">>>> C-APDU: " + Utils.bytesToHex(commandAPDU.getBytes()));
            System.out.println("<< SW: " + String.format("%04X", responseAPDU.getSW()));
            System.out.println("<< R-APDU: " + Utils.bytesToHex(responseAPDU.getBytes()));
            System.out.println("<< Decoded: " + Utils.bytesToString(responseAPDU.getData()));
        }
    }

    public static void script2(CardSimulator cardSimulator, ResponseAPDU responseAPDU, CommandAPDU commandAPDU, CardChannel cardChannel) throws CardException {
        String commandString = null;
        System.out.println("====================vidu====================");
        cardSimulator.selectApplet(AIDUtil.create("A0000000020101"));
        List<String> listCommands1 = new ArrayList<>();
        listCommands1.add("00000000");
        listCommands1.add("00010000");
        listCommands1.add("00000000");
        listCommands1.add("00000000");
        listCommands1.add("00000000");
        String msg = "";
        for (int i = 0; i < listCommands1.size(); i++) {
            if (i == 0) {
                msg = "show";
            } else if (i == 1) {
                msg = "add info";
            } else if (i == 2) {
                msg = "show";
            } else if (i == 3) {
                msg = "show after deselect";
                reSelectApplet(commandAPDU, responseAPDU, cardChannel, Utils.hexStringToBytes("A0000000020101"));
            } else if (i == 4) {
                msg = "show after reset";
                System.out.println("-----apdu reset and reselect-----");
                cardSimulator.reset();
                commandAPDU = new CommandAPDU(0x00, 0xA4, 0x04, 0x00, Utils.hexStringToBytes("A0000000020101"));
                sendApdu(responseAPDU, commandAPDU, cardChannel);
            }

            System.out.println("-----apdu " + msg + "-----");
            commandString = listCommands1.get(i);
            commandAPDU = new CommandAPDU(Utils.hexStringToBytes(commandString));
            responseAPDU = cardChannel.transmit(commandAPDU);
            System.out.println(">>>> C-APDU: " + Utils.bytesToHex(commandAPDU.getBytes()));
            System.out.println("<< SW: " + String.format("%04X", responseAPDU.getSW()));
            System.out.println("<< R-APDU: " + Utils.bytesToHex(responseAPDU.getBytes()));
//            System.out.println("<< Decoded: " + Utils.bytesToString(responseAPDU.getData()));
        }

        System.out.println("====================bai1====================");
        cardSimulator.selectApplet(AIDUtil.create("A0000000020102"));
        List<String> listCommands2 = new ArrayList<>();
        listCommands2.add("000100000431313132");
        listCommands2.add("000100000431313132");
        listCommands2.add("00020000");
        listCommands2.add("00020000");
        listCommands2.add("000100000431313131");
        listCommands2.add("00020000");
        for (int i = 0; i < listCommands2.size(); i++) {
            if (i == 0) {
                msg = "wrong 1";
            } else if (i == 1) {
                msg = "wrong 2";
            } else if (i == 2) {
                msg = "show counter";
            } else if (i == 3) {
                msg = "show counter after reset";
                System.out.println("-----apdu reset and reselect-----");
                cardSimulator.reset();
                commandAPDU = new CommandAPDU(0x00, 0xA4, 0x04, 0x00, Utils.hexStringToBytes("A0000000020102"));
                sendApdu(responseAPDU, commandAPDU, cardChannel);
            } else if (i == 4) {
                msg = "correct";
            } else if (i == 5) {
                msg = "show counter";
            }

            System.out.println("-----apdu " + msg + "-----");
            commandString = listCommands2.get(i);
            commandAPDU = new CommandAPDU(Utils.hexStringToBytes(commandString));
            responseAPDU = cardChannel.transmit(commandAPDU);
            System.out.println(">>>> C-APDU: " + Utils.bytesToHex(commandAPDU.getBytes()));
            System.out.println("<< SW: " + String.format("%04X", responseAPDU.getSW()));
            System.out.println("<< R-APDU: " + Utils.bytesToHex(responseAPDU.getBytes()));
//            System.out.println("<< Decoded: " + Utils.bytesToString(responseAPDU.getData()));
        }

        System.out.println("====================bai2====================");
        cardSimulator.selectApplet(AIDUtil.create("A0000000020103"));
        List<String> listCommands3 = new ArrayList<>();
        String info = "CT060431;Nguyen Huu Nhat Quang;01-10-2003;Ha Noi";
        int hexStringLen = info.length();
        String hexString = Integer.toHexString(hexStringLen) + Utils.bytesToHexNonSpace(Utils.stringToBytes(info));
        listCommands3.add("00010000" + hexString);
        listCommands3.add("00020000");
        listCommands3.add("00020000");
        for (int i = 0; i < listCommands3.size(); i++) {
            if (i == 0) {
                msg = "input";
            } else if (i == 1) {
                msg = "show 1";
            } else if (i == 2) {
                msg = "show 2";
            }

            System.out.println("-----apdu " + msg + "-----");
            commandString = listCommands3.get(i);
            commandAPDU = new CommandAPDU(Utils.hexStringToBytes(commandString));
            responseAPDU = cardChannel.transmit(commandAPDU);
            System.out.println(">>>> C-APDU: " + Utils.bytesToHex(commandAPDU.getBytes()));
            System.out.println("<< SW: " + String.format("%04X", responseAPDU.getSW()));
            System.out.println("<< R-APDU: " + Utils.bytesToHex(responseAPDU.getBytes()));
            System.out.println("<< Decoded: " + Utils.bytesToString(responseAPDU.getData()));
        }
    }

    public static void reSelectApplet(CommandAPDU commandAPDU, ResponseAPDU responseAPDU, CardChannel cardChannel, byte[] aid) throws CardException {
        byte[] aidSelected = Utils.hexStringToBytes("A0000000000101");
        commandAPDU = new CommandAPDU(0x00, 0xA4, 0x04, 0x00, aidSelected);
        sendApdu(responseAPDU, commandAPDU, cardChannel);

        commandAPDU = new CommandAPDU(0x00, 0xA4, 0x04, 0x00, aid);
        sendApdu(responseAPDU, commandAPDU, cardChannel);
    }
}
