package org.example;

public class Boy {
    Agreement agree;
    public Boy(Agreement agreement) {
        this.agree = agreement;
    }

    public static void main(String[] args) {
        Boy boy = new Boy(new Girl());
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