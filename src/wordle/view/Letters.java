package wordle.view;

import java.util.HashMap;

public class Letters {
    private HashMap<String, String> characterColorMap; 

    public void initialiseColourDict() {
        characterColorMap = new HashMap<>();
        characterColorMap.put("a", "grey"); 
        characterColorMap.put("b", "grey"); 
        characterColorMap.put("c", "yellow"); 
        characterColorMap.put("d", "green"); 
        characterColorMap.put("e", "grey"); 
        characterColorMap.put("f", "grey"); 
        characterColorMap.put("g", "grey"); 
        characterColorMap.put("h", "grey"); 
        characterColorMap.put("i", "grey"); 
        characterColorMap.put("j", "grey"); 
        characterColorMap.put("k", "grey"); 
        characterColorMap.put("l", "grey"); 
        characterColorMap.put("m", "grey"); 
        characterColorMap.put("n", "grey"); 
        characterColorMap.put("o", "grey"); 
        characterColorMap.put("p", "grey"); 
        characterColorMap.put("q", "grey"); 
        characterColorMap.put("r", "grey"); 
        characterColorMap.put("s", "grey"); 
        characterColorMap.put("t", "grey"); 
        characterColorMap.put("u", "grey"); 
        characterColorMap.put("v", "grey"); 
        characterColorMap.put("w", "grey"); 
        characterColorMap.put("x", "grey"); 
        characterColorMap.put("y", "grey"); 
        characterColorMap.put("z", "grey"); 
    }

    /**
     * update the colors associated with each character 
     * @param letter the letter that we want to update
     * @param color the color that we want it to be associated with 
     */
    public void updateColors(String letter, String color){
        if (color.equals("grey")|| color.equals("yellow")||color.equals("green")){
            characterColorMap.put(letter, color); 
        }
        else {
            System.out.println("Attempt to add invalid color"); 

        }
    }

    /**
     * get the colour associated with the letter passed in 
     * @param letter the letter that we want to find the asosciated colour of 
     * @return the string representation of the color
     */
    public String getLetColor(String letter){
        return characterColorMap.get(letter); 
    }

} 
