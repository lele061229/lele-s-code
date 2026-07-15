package enumtest;

public enum Order {
    PAYMENT_PENDING("待支付"),PROCESSING("处理中");
    private String name;



    private Order(String name){
    this.name=name;
    };
    private void SetName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
}
