package org.example;


public class Boy implements DI {
    Agreement agreement;
    public static void main(String[] args) {
        Boy boy = new Boy();
        boy.inject(new Girl());
        boy.chatWithGirlMethod1();
        boy.chatWithGirlMethod2();
    }

    public void chatWithGirlMethod1() {
        agreement.chat();
    }

    public void chatWithGirlMethod2() {
        agreement.chat();
    }

    @Override
    public void inject(Agreement agreement){
        this.agreement = agreement;
    }
}