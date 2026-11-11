class Local {
    static Local login;
    private Local(){

    }
    public static Local getInstance(){
        if(login==null){
            login = new Local();
        }
        return login;
    }
}
class Facebook{
    public static void main(String[] args) {
        Local x = Local.getInstance();
        System.out.println(x);
    }
}