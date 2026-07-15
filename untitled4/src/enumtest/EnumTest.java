package enumtest;

import java.sql.SQLOutput;

public class EnumTest{
    public static void main(String[] args){
        Order O1 = Order.PAYMENT_PENDING;
        System.out.println(O1.getName());

        switch(O1){
            case PAYMENT_PENDING->System.out.println("待支付状态");
            case PROCESSING->System.out.println("处理中");
        }
            Order[] arr = Order.values();
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

    }
}