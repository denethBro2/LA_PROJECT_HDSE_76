package org.example;

public class Boy {
    Agree agree =  new Girl();

    public static void main(String[] args) {
        Boy boy = new Boy();
        boy.chatWithGirlMethod1();
        boy.chatWithGirlMethod2();
    }
    public void chatWithGirlMethod1(){
        agree.chat();
    }
    public void chatWithGirlMethod2(){
        agree.chat();
    }
}