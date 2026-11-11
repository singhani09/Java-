class User{
    static User login;
    private User(){

    }
    public static User getInstance(){
        if (login==null){
            login = new User();
        }
        return login;
    }

}
class Linkedin{

    public static void main(String[] args) {
        User x = User.getInstance();
        System.out.println(x);
        User y = User.getInstance();
        System.out.println(y);
    }
}