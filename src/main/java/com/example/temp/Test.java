package com.example.temp;

///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package com.example.client;
//
//import com.example.MyApplet;
//import com.example.applet.lab1.HelloKMAApplet;
//import com.example.applet.lab1.PrintInfoApplet;
//import com.licel.jcardsim.smartcardio.CardSimulator;
//import com.licel.jcardsim.utils.AIDUtil;
//import java.util.ArrayList;
//import java.util.List;
//
///**
// *
// * @author nhnquang
// */
//public class Test {
//
//    public static void main(String[] args) {
//        List<MyApplet> myApplets = new ArrayList<>();
//        myApplets.add(new MyApplet(HelloKMAApplet.class, AIDUtil.create("A0000000010101")));
//        myApplets.add(new MyApplet(PrintInfoApplet.class, AIDUtil.create("A0000000010101")));
//
//        // create simulator
//        CardSimulator cardSimulator = new CardSimulator();
//
//        // install applet
//        for (MyApplet myApplet : myApplets) {
//            cardSimulator.installApplet(myApplet.getAid(), myApplet.getClassName());
//        }
//
//        // set default applet is the first
//        setDefaultApplet(cardSimulator, myApplets.get(0));
//        
//        
//    }
//    
//    public static void setDefaultApplet(CardSimulator cardSimulator, MyApplet myApplet){
//        cardSimulator.selectApplet(myApplet.getAid());
//    }
//}
