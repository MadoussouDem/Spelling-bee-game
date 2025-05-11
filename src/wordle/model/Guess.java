/**
 * @author Thu Ngo 
 */

package wordle.model;


import wordle.model.Dictionary; 
import wordle.view.Letters; 


public class Guess {
    private String guess; 
    private Letters letterColours = new Letters(); 

    public Letters getLetteColoursDict(){
        return letterColours; 
    }

    public boolean isLetterInRightIndex(String guess){

    }
}
