public class task2 {
    public static void main(String[] args) {
        String[] O = {
            " *****  ",
            "*     * ",
            "*     * ",
            "*     * ",
            "*     * ",
            "*     * ",
            " *****  "
        };

        String[] O1 = {
            " *****  ",
            "*     * ",
            "*     * ",
            "*     * ",
            "*     * ",
            "*     * ",
            " *****  "
        };


        
        
        String[] P = {
            "******  ",
            "*     * ",
            "*     * ",
            "******  ",
            "*       ",
            "*       ",
            "*       "
        };


        String[] S = {
            " ****** ",
            "*       ",
            "*       ",
            " *****  ",
            "       *",
            "       *",
            " ****** "
        };

        for(int i=0;i<7;i++){
            String banner=String.join("",O[i],O1[i],P[i],S[i]);
            System.out.println(banner);
        }
    }
}
