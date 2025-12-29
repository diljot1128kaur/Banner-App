public class task1 {
    static class Banner{
       
        String message="OOPS";
        void showMessage(){
            System.out.println(message);
        }
    }
    public static void main(String[] args) {
        Banner b=new Banner();
        b.showMessage();
    }
}
