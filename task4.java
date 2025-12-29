import java.util.HashMap;

public class task4 {
     static class CharacterPatternMap {
        Character character;
        String[] pattern;

        public CharacterPatternMap(Character character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }
        public Character getCharacter() {
            return character;
        }
        public String[] getPattern() {
            return pattern;
        }
    }
    public static CharacterPatternMap[] createCharacterPatternMaps() {
        CharacterPatternMap o =new CharacterPatternMap('O',new String[] {
            "   *   ",
            " *   * ",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            " *   * ",
            "   *   "
        });
        CharacterPatternMap p = new CharacterPatternMap('P', new String[] {
            "**   ",
            "*    * ",
            "*     *",
            "*    * ",
            "**   ",
            "**       ",
            "**       ",
            "**       ",
            "**       ",
        });
        CharacterPatternMap s = new CharacterPatternMap('S', new String[] {
            "   ***   ",
            " **        ",
            "**         ",
            " **        ",
            "   ***   ",
            "        ** ",
            "         **",
            "        ** ",
            "   ***   "
        });
        return new CharacterPatternMap[] {o,p,s};
    }
    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charmaps) {
        for (CharacterPatternMap charmap : charmaps) {
            if (ch == charmap.getCharacter()) {
                return charmap.getPattern();
            }
        }
        return new String[]{};
    }
    public static void printMessage(String message, CharacterPatternMap[] charmaps) {
        int height = charmaps[0].getPattern().length;
        for (int row = 0; row < height; row++) {
            for (char ch : message.toCharArray()) {
                String[] pattern = getCharacterPattern(ch, charmaps);
                if (pattern.length > 0) {
                    System.out.print(pattern[row] + "  ");
            }
        }
        System.out.println();
    }
    }
 public static HashMap<Character, String[]> createCharacterMap() {
        HashMap<Character, String[]> map = new HashMap<>();
        map.put('O', new String[] {
            "   *   ",
            " *   * ",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            " *   * ",
            "   *   "
        });
        map.put('P', new String[] {
            "**   ",
            "*    * ",
            "*     *",
            "*    * ",
            "**   ",
            "**       ",
            "**       ",
            "**       ",
            "**       ",
        });
        map.put('S', new String[] {
            "   ***   ",
            " **        ",
            "**         ",
            " **        ",
            "   ***   ",
            "        ** ",
            "         **",
            "        ** ",
            "   ***   "
        });
        return map;
    }
    public static void displayBanner(String message, HashMap<Character, String[]> charmap){
        int patternheight = charmap.get('O').length;
        for (int row = 0; row < patternheight; row++) {
            for (char ch : message.toUpperCase().toCharArray()) {
                String[] pattern = charmap.get(ch);
                if (pattern != null) {
                    System.out.print(pattern[row] + "  ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        CharacterPatternMap[] charmaps = createCharacterPatternMaps();
        String message = "OOPS";
        printMessage(message, charmaps);
    }
}
