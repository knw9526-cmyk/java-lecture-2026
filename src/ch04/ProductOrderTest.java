package ch04;

public class ProductOrderTest {
    static void main() {
ProductOrder product01 = new ProductOrder();
product01.productName = "키보드";
product01.price = 20000;
product01.quantity = 3;

        ProductOrder product02 = new ProductOrder();
        product02.productName = "마우스";
        product02.price = 55000;
        product02.quantity = 7;

        ProductOrder product03 = new ProductOrder();
        product03.productName = "모니터";
        product03.price = 64000;
        product03.quantity = 4;

        //ProductOrder [] orders = new ProductOrder[5];
        //orders[0]= productOrder01;
        //orders[1]= productOrder02;
        //orders[2]= productOrder03;
        //orders[3]= productOrder04;
        //orders[4]= productOrder05;
        int totalPrice = 0;
        ProductOrder [] orders = {product01,product02,product03};
        for(int i = 0; i < orders.length; i++ ){
            System.out.println("상품명 : "+orders[i].productName+", 수량 : "+orders[i].quantity+", 가격 : "+orders[i].price);
            totalPrice+= orders[i].price*orders[i].quantity;
        }
        System.out.println(" 총액 : "+totalPrice);
    }
}


