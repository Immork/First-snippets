import java.util.*;

public class CopyOfGame2 
{
    static int grid[][]=new int[5][5];
    static boolean game=true;
    static int inputrow,inputcol;
    static int surroundingmines=0;

    public static void grid3Checker()
    {
        surroundingmines=0;
        //UP
        if(inputrow-1>=0 && grid[inputrow-1][inputcol]==10)
        {
            surroundingmines++;           
        }
        //DOWN
        if(inputrow+1<=4 && grid[inputrow+1][inputcol]==10)
        {
            surroundingmines++;          
        }
        //LEFT
        if(inputcol-1>=0 && grid[inputrow][inputcol-1]==10)
        {
            surroundingmines++;         
        }
        //RIGHT
        if(inputcol+1<=4 && grid[inputrow][inputcol+1]==10)
        {
            surroundingmines++;         
        }
        //UP-LEFT
        if(inputrow-1>=0 && inputcol-1>=0 && grid[inputrow-1][inputcol-1]==10)
        {
            surroundingmines++;         
        }
        //UP-RIGHT
        if(inputrow-1>=0 && inputcol+1<=4 && grid[inputrow-1][inputcol+1]==10)
        {
            surroundingmines++;         
        }       
        //DOWN-LEFT
        if(inputrow+1<=4 && inputcol-1>=0 && grid[inputrow+1][inputcol-1]==10)
        {
            surroundingmines++;         
        }
        //DOWN-RIGHT
        if(inputrow+1<=4 && inputcol+1<=4 && grid[inputrow+1][inputcol+1]==10)
        {
            surroundingmines++;         
        }
    }

    public static void main()
    {
        Random r=new Random();
        Scanner s=new Scanner(System.in);

        //GRID MAKING
        for(int row=0;row<=4;row++)
        {
            for(int col=0;col<=4;col++)
            {
                int select=r.nextInt(1,6);
                if(select==1)
                {
                    grid[row][col]=10;
                }
            }
        }       
        while(game==true)
        {
            System.out.println("   1  2  3  4  5");
            System.out.println("    -----------------");
            for (int row = 0; row <= 4; row++) {
                System.out.print(row + 1+" "); // row number, left-aligned in 3 spaces
                for (int col = 0; col <= 4; col++) {
                    if (grid[row][col] == 0 || grid[row][col] == 10) {
                        System.out.printf(" □ ");
                    } else if (grid[row][col] == 99) {
                        System.out.printf(" 0 ");
                    } else {
                        System.out.print(" "+grid[row][col]+" ");
                    }
                }
                System.out.println();
            }

            System.out.print("Enter the row number:");
            inputrow= s.nextInt()-1;
            System.out.print("Enter the column number:");
            inputcol= s.nextInt()-1;
            
            if(grid[inputrow][inputcol]==10)
            {
                System.out.println("There was a mine!! GAME OVER");
                System.exit(0);
            }
            grid3Checker();
            if(surroundingmines==0)
            {
                grid[inputrow][inputcol]=99;
            }
            else
            {
                grid[inputrow][inputcol]=surroundingmines;
            }
        }
    }
}

