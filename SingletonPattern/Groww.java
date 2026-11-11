class Trader{
    static Trader investment;
    private Trader(){
        

    }
    public static Trader getInstance(){
        if(investment==null){
            investment=new Trader();
        }
        return investment;
    }
}
class Groww{
    public static void main(String[] args) {
        Trader x = Trader.getInstance();
        System.out.println(x);
    }
}