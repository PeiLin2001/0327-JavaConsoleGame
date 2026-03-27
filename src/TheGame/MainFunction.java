package TheGame;

import java.util.Scanner;

public class MainFunction {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		BlueStage blue = new BlueStage();
		GreenStage green = new GreenStage();
		Redstage red = new Redstage();
		Chapter0 story = new Chapter0();
		
		story.Prologue();
		blue.start();
        green.start();
        red.start();
        story.end();
		
	}

}
