package board;
import java.util.*;
class createBoard{
	static char[][] board;
	
	createBoard(){
		board= new char[3][3];
		initboard();
	}

	
    static void initboard() {
    	     for(int i=0;i<board.length;i++) {
    	    	    for(int j=0;j<board[i].length;j++) {
    	    	    	    board[i][j]=' ';
    	    	    }
    	     }
    }
    
    static void boardprint() {
    	System.out.println("-------------");
    	for(int i=0;i<board.length;i++) {
    		System.out.print("| ");
    		for(int j=0;j<board[i].length;j++) {
    		  System.out.print(board[i][j]+" | ");
    		}
    		System.out.println();
    		System.out.println("-------------");
    	}
    }
    
    static void printvalue(int a ,int b,char val) {
    	if(a>=0 && a<=2 && b>=0 && b<=2) {
      	 board[a][b]=val;
    	}
    	else {
    		System.out.println("Invalid Input");
    	}
    	 
    }
   
    static boolean colinput(){
    	     for(int j=0;j<3;j++) {
    	    	    if( board[0][j] != ' ' && board[0][j] == board[1][j] && board[1][j]== board[2][j] ){
    	    	    	      return true;
    	    	    }
    	     }
    	     return false;
    }
    
   static boolean rowinput(){
	     for(int i=0;i<3;i++) {
	    	    if(board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1]== board[i][2] ){
	    	    	      return true;
	    	    }
	     }
	     return false;
}
   static boolean daignalinput(){
	     for(int j=0;j<3;j++) {
	    	    if( (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) || 
	    	    		( board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) ){
	    	    	      return true;
	    	    }
	     }
	     return false;
}  
}

class HumanPlayers{
	String name;
	char val;
	
	HumanPlayers(String name,char val){
		this.name=name;
		this.val = val;	
	}
	
	void movevalue() {
		Scanner scan = new Scanner(System.in);
		int row;
		int col;
		do {
			System.out.println("Enter the row and col");
			row=scan.nextInt();
			col=scan.nextInt();
		}while(! isvalid(row,col));
			createBoard.printvalue(row ,col,val);
	}
	
	boolean isvalid(int row ,int col) {
		if(row>=0 && row<=2 && col>=0 && col<=2) {
			if(createBoard.board[row][col]== ' ') {
			   return true ;
			}
		}
		return false;
	}	
}

public class TicTacToe {
	public static void main(String[] args) {
		createBoard c= new createBoard();
		HumanPlayers player1 = new HumanPlayers("Saran",'X');
		HumanPlayers player2 = new HumanPlayers("Salman",'O');
		
		HumanPlayers currentplayer;
		currentplayer=player1;
		
		while(true) {
		System.out.println(currentplayer.name+" your  turn");
		currentplayer.movevalue();
		createBoard.boardprint();
		
		if(createBoard.colinput() || createBoard.rowinput() || createBoard.daignalinput()) {
			System.out.println(currentplayer.name+" has won");
			 break;
		}
		else {
			if(currentplayer == player1) {
				currentplayer = player2;
			}
			else {
				currentplayer=player1;
			}
		}
	  }     
	}
}
