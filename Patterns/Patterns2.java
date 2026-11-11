class Patterns2{
    public static void run(int n ){
        for(int i = 0 ; i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        run(8);
    }
}


