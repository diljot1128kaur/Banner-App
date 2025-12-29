public class task3 {
    public static String[] getpatternO(){

        String[] O = {
            " *****  ",
            "*     * ",
            "*     * ",
            "*     * ",
            "*     * ",
            "*     * ",
            " *****  "
        };
        return O;
        
    }
    public static String[] getpatternP(){

        String[] P = {
            "******  ",
            "*     * ",
            "*     * ",
            "******  ",
            "*       ",
            "*       ",
            "*       "
        };
        return P;
        
    }
    public static String[]  getpatternP1(){
        String[] P = {
            "******  ",
            "*     * ",
            "*     * ",
            "******  ",
            "*       ",
            "*       ",
            "*       "
        };
        return P;
    }
    public static String[] getpatternS(){

        String[] S = {
            " ****** ",
            "*       ",
            "*       ",
            " *****  ",
            "       *",
            "       *",
            " ****** "
        };
        return S;
        
    }
    public static void printpattern(){
        String[] O=getpatternO();
        String[] P=getpatternP();
        String[] P1=getpatternP1();
        String[] S=getpatternS();

        for(int i=0;i<7;i++){
            String banner=String.join("",O[i],P[i],P1[i],S[i]);
            System.out.println(banner);
        }
    }
    public static void main(String[] args) {
        printpattern();
        
    }
}
