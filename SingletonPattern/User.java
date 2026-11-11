class Insta{
    static Insta login;

    private Insta() {
    }

    public static Insta getInstance(){
        if(login == null){
            login = new Insta();
        }
        return login;
    }
    

}
class User{
    public static void main(String[] args) {
        Insta x = Insta.getInstance();
        System.out.println(x);
        
}
}