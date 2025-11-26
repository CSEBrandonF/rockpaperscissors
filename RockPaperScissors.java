//Brandon Ford
import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {

	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		
		Random random = new Random();
		
		boolean run = false;
		
		int cScore = 0;
		
		int pScore = 0;
		
		String playAgain =("");
		
		System.out.println("Welcome to rock, paper, or scissors, would you like to play? yes or no  ");
		
		String start= key.nextLine();
		
		if(start.equalsIgnoreCase("yes"))
		{
			run = true;
		}
		else if(start.equalsIgnoreCase("no") )
		{
			System.out.println("Thanks for Playing!");
			run = false;
		}
		else 
		{
			run = false;
			System.out.println("Thanks for Playing!");
			System.exit(0);
		}
		
	
		
		//This While loop enable the game to loop
		while(run ==true) {
			
			for(int i = 1;i <= 3 ; i++ ){
			System.out.println("rock, paper, or scissors? ");
		
			String pChoice = key.nextLine();
			
			int cChoice = random.nextInt(3);
			
			
			//Rock Statements
			if(pChoice.equalsIgnoreCase("rock") && cChoice == 0) 
			{
				System.out.println("Computer choose rock,its a Tie! ");
				cScore = cScore + 0;
				pScore = pScore + 0;
				System.out.println("You:"+pScore+" Computer:"+cScore);
				
				
			}
			else if(pChoice.equalsIgnoreCase("rock") && cChoice == 1 ) 
			{
				System.out.println("Computer choose paper,You Lost!");
				cScore = cScore + 1;
				pScore = pScore + 0;
				System.out.println("You:"+pScore+" Computer:"+cScore);
			}
			else if(pChoice.equalsIgnoreCase("rock") && cChoice == 2) 
			{
				System.out.println("Computer choose scissors,You Won!");
				cScore = cScore + 0;
				pScore = pScore + 1;
				System.out.println("You:"+pScore+" Computer:"+cScore);
			}
			
			
			//Paper Statements
			if(pChoice.equalsIgnoreCase("paper") && cChoice == 0) 
			{
				System.out.println("Computer choose rock,You Won!");
				cScore = cScore + 0;
				pScore = pScore + 1;
				System.out.println("You:"+pScore+" Computer:"+cScore);
				
			}
			else if(pChoice.equalsIgnoreCase("paper") && cChoice == 1 ) 
			{
				System.out.println("Computer choose paper,Its a Tie!");
				cScore = cScore + 0;
				pScore = pScore + 0;
				System.out.println("You:"+pScore+" Computer:"+cScore);
			}
			else if(pChoice.equalsIgnoreCase("paper") && cChoice == 2) 
			{
				System.out.println("Computer choose scissors,You Lost!");
				cScore = cScore + 1;
				pScore = pScore + 0;
				System.out.println("You:"+pScore+" Computer:"+cScore);
			}
			
			
            //Scissors Statements
			if(pChoice.equalsIgnoreCase("scissors") && cChoice == 0) 
			{
				System.out.println("Computer choose rock,You Lost!");
				cScore = cScore + 1;
				pScore = pScore + 0;
				System.out.println("You:"+pScore+" Computer:"+cScore);
				
			}
			if(pChoice.equalsIgnoreCase("scissors") && cChoice == 1 ) 
			{
				System.out.println("Computer choose paper,You Won!");
				cScore = cScore + 0;
				pScore = pScore + 1;
				System.out.println("You:"+pScore+" Computer:"+cScore);
			}
			else if(pChoice.equalsIgnoreCase("scissors") && cChoice == 2) 
			{
				System.out.println("Computer choose scissors,Its a Tie!");
				cScore = cScore + 0;
				pScore = pScore + 0;
				System.out.println("You:"+pScore+" Computer:"+cScore);
			}
			
			

		}

			System.out.println("Good Game!");
			//This section concludes the loop and allows the user to play again
			if(cScore > pScore) 
			{
				System.out.println("You Lose!");
				System.out.println("Would you like to play again yes or no");
				
				
				
			}
			else if(pScore > cScore)
			{
				System.out.println("You Win!");
				System.out.println("Would you like to play again yes or no");	
			}
			else if(pScore == cScore)
			{
				System.out.println("You Win!");
				System.out.println("Would you like to play again yes or no");	
			}
			
			playAgain = key.nextLine();
		
			if(playAgain.equalsIgnoreCase("yes"))
			{
				System.out.println("Let's play again!");
				pScore = 0;
				cScore = 0;
				run = true;
			}
			else if(playAgain.equalsIgnoreCase("no"))
			{
				System.out.println("Thank for Playing");
				run = false;
			
			}
			else 
			{
				System.out.println("Thank for Playing");
				run = false;	
			}
		
		
		}
		

			
		System.exit(0);		

	}


}
	
