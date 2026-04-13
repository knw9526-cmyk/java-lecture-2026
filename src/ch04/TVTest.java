package ch04;

public class TVTest {
    static void main() {
        TV myTv = new TV();
        myTv.brand="samsung";
        myTv.size= 60;
        myTv.pixel = 30000000;
        myTv.turnOn();
        myTv.showInfo();
        myTv.volumnUp();
        myTv.volumnUp();
        myTv.volumnUp();
        myTv.volumnUp();
        myTv.volumnUp();
        myTv.volumnUp();
        myTv.volumnUp();

        myTv.volumnDown();
        myTv.volumnDown();
        myTv.volumnDown();
        myTv.volumnDown();



        myTv.turnOff();
        TV yourTv = new TV();
        yourTv.brand="LG";
        yourTv.size= 70;
        yourTv.pixel = 40000000;
        yourTv.showInfo();
    }
}



