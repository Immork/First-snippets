import java.util.Random;
import java.util.Scanner;
public class Solitaire 
{
    public static void main()
    {             
        Random r=new Random();
        Scanner s=new Scanner(System.in);
        int p[]=new int[13];
        int pp[]=new int[200];
        int grid[][]=new int[25][8];

        int i,j=0,deck=0,row,column,count=0,scl=0,dcl=0,win=0,score=100; 
        while(deck!=7)
        {
            for(i=0; i<=12; i++)
            {                
                p[i]=r.nextInt(1,14);                               
                for(int j0=0;j0<i;j0++)
                {
                    while(p[i]==p[j0]){p[i]=r.nextInt(1,14);}
                    for(int j1=0;j1<i;j1++)
                    {
                        while(p[i]==p[j1]){p[i]=r.nextInt(1,14);}                
                        for(int j2=0;j2<i;j2++)
                        {
                            while(p[i]==p[j2]){p[i]=r.nextInt(1,14);}                                                
                            for(int j3=0;j3<i;j3++)
                            {
                                while(p[i]==p[j3]){p[i]=r.nextInt(1,14);}                                                              
                            }}}}}           
            for(i=0;i<=12;i++){pp[count]=p[i];count++;}
            deck++;
        }
        for(column=0,i=0;column<=24;column++)              
        {
            for(row=0;row<=7;row++)
            {
                grid[column][row]=pp[i];
                pp[i]=0;
                i++;
                if(i==0){break;}
            }} 
        for(i=24;i>=0;i--){if(grid[i][0]!=0){scl=i;break;}}
        for(i=24;i>=0;i--){if(grid[i][1]!=0){dcl=i;break;}}
        scl=Math.max(scl,dcl);
        for(i=24;i>=0;i--){if(grid[i][2]!=0){dcl=i;break;}}
        scl=Math.max(scl,dcl);
        for(i=24;i>=0;i--){if(grid[i][3]!=0){dcl=i;break;}}
        scl=Math.max(scl,dcl);
        for(i=24;i>=0;i--){if(grid[i][4]!=0){dcl=i;break;}}
        scl=Math.max(scl,dcl);
        for(i=24;i>=0;i--){if(grid[i][5]!=0){dcl=i;break;}}
        scl=Math.max(scl,dcl);
        for(i=24;i>=0;i--){if(grid[i][6]!=0){dcl=i;break;}}
        scl=Math.max(scl,dcl);
        for(i=24;i>=0;i--){if(grid[i][7]!=0){dcl=i;break;}}
        scl=Math.max(scl,dcl);
        System.out.println("                       SCORE="+score+"                     ");
        System.out.println("  C1  |  C2  |  C3  |  C4  |  C5  |  C6  |  C7  |  C8  |");
        System.out.println(".........................................................");
        for(column=0,count=0;column<=scl+1;column++)              
        {
            for(row=0;row<=7;row++)
            {
                if(grid[column][row]/10==0 && grid[column][row]!=0)
                {
                    System.out.print(" ");
                    System.out.print("  "+grid[column][row]+"  |");
                }
                else if(grid[column][row]!=0){System.out.print("  "+grid[column][row]+"  |");}
                count++;
                if(count==8){System.out.println();count=0;}
            }
        }

        //000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000

        while(win!=1)
        {
            System.out.print("Source Coloum:");
            int sc=s.nextInt();
            while(sc<1 || sc>8)
            {
                System.out.println();
                System.out.println("Invalid Input");
                System.out.println("Source column cannot be less than 1 or greater than 8");
                System.out.print("Source Coloum:");
                sc=s.nextInt();
            }
            System.out.print("No of cards:");
            int nc=s.nextInt();
            while(nc<1 || nc>12)
            {
                System.out.println();
                System.out.println("Invalid Input");
                System.out.println("You connot move more than 12 cards");
                System.out.print("No of cards:");
                nc=s.nextInt();            
            }
            System.out.print("Destination Column:");
            int dc=s.nextInt();
            while(dc<1 || dc>8)
            {
                System.out.println();
                System.out.println("Invalid Input");
                System.out.println("Destination column cannot be less than 1 or greater than 8");
                System.out.print("Destination Column:");
                dc=s.nextInt();            
            }
            while(dc==sc)
            {
                System.out.println();
                System.out.println("Both source and destination column are same, please enter proper values");
                System.out.print("Source Coloum:");
                sc=s.nextInt();
                while(sc<1 || sc>8)
                {
                    System.out.println();
                    System.out.println("Invalid Input");
                    System.out.println("Source column cannot be less than 1 or greater than 8");
                    System.out.print("Source Coloum:");
                    sc=s.nextInt();
                }
                System.out.println();
                System.out.print("No of cards:");
                nc=s.nextInt();
                while(nc<1 || nc>12)
                {
                    System.out.println();
                    System.out.println("Invalid Input");
                    System.out.println("You connot move more than 12 cards");
                    System.out.print("No of cards:");
                    nc=s.nextInt();            
                }
                System.out.println();
                System.out.print("Destination Column:");
                dc=s.nextInt();
                while(dc<1 || dc>8)
                {
                    System.out.println();
                    System.out.println("Invalid Input");
                    System.out.println("Destination column cannot be less than 1 or greater than 8");
                    System.out.print("Destination Column:");
                    dc=s.nextInt();            
                }
            }

            for(i=24;i>=0;i--){if(grid[i][sc-1]!=0&&i!=0){scl=i;break;}else if(i==0){scl=i;}}
            for(i=24;i>=0;i--){if(grid[i][dc-1]!=0&&i!=0){dcl=i;break;}else if(i==0){dcl=i;}}
            boolean rc=true;
            for(i=1;i<nc;i++){if(grid[scl-i][sc-1]!=grid[scl-(i-1)][sc-1]+1){rc=false;break;}}
            if(grid[dcl][dc-1]==0&&grid[scl][sc-1]!=0&&rc==true)
            {
                dcl--;
                for(i=nc;i>=1;i--){grid[dcl++][dc-1]=grid[scl-(i-1)][sc-1];grid[scl-(i-1)][sc-1]=0;}
                score--;
            }                 
            else if(grid[scl-(nc-1)][sc-1]+1==grid[dcl][dc-1]&&rc==true) 
            {
                for(i=nc;i>=1;i--){grid[dcl+=1][dc-1]=grid[scl-(i-1)][sc-1];grid[scl-(i-1)][sc-1]=0;}
                score--;
            }
            else{System.out.println("Invalid Move");}

            for(i=24;i>=0;i--){if(grid[i][0]!=0){scl=i;break;}}
            for(i=24;i>=0;i--){if(grid[i][1]!=0){dcl=i;break;}}
            scl=Math.max(scl,dcl);
            for(i=24;i>=0;i--){if(grid[i][2]!=0){dcl=i;break;}}
            scl=Math.max(scl,dcl);
            for(i=24;i>=0;i--){if(grid[i][3]!=0){dcl=i;break;}}
            scl=Math.max(scl,dcl);
            for(i=24;i>=0;i--){if(grid[i][4]!=0){dcl=i;break;}}
            scl=Math.max(scl,dcl);
            for(i=24;i>=0;i--){if(grid[i][5]!=0){dcl=i;break;}}
            scl=Math.max(scl,dcl);
            for(i=24;i>=0;i--){if(grid[i][6]!=0){dcl=i;break;}}
            scl=Math.max(scl,dcl);
            for(i=24;i>=0;i--){if(grid[i][7]!=0){dcl=i;break;}}
            scl=Math.max(scl,dcl);
            System.out.println();
            System.out.println("                       SCORE="+score+"                     ");
            System.out.println("  C1  |  C2  |  C3  |  C4  |  C5  |  C6  |  C7  |  C8  |");
            System.out.println(".........................................................");
            for(column=0,count=0;column<=scl+1;column++)              
            {
                for(row=0;row<=7;row++)
                {
                    if(grid[column][row]/10==0 && grid[column][row]!=0)
                    {
                        System.out.print(" ");
                        System.out.print("  "+grid[column][row]+"  |");
                    }
                    else if(grid[column][row]!=0){System.out.print("  "+grid[column][row]+"  |");}
                    if(grid[column][row]==0){System.out.print("       ");}
                    count++;
                    if(count==8){System.out.println();count=0;}
                }
            }
            count=0;
            for(i=24;i>=11;i--){if(grid[i][0]!=0){if(grid[i][0]!=1){break;}else{for(j=1;j<=13;j++){if(grid[i--][0]!=j){break;}if(j==13){count=0;}}}}}              
            for(i=24;i>=11;i--){if(grid[i][1]!=0){if(grid[i][1]!=1){break;}else{for(j=1;j<=13;j++){if(grid[i--][1]!=j){break;}if(j==13){count=1;}}}}}
            for(i=24;i>=11;i--){if(grid[i][2]!=0){if(grid[i][2]!=1){break;}else{for(j=1;j<=13;j++){if(grid[i--][2]!=j){break;}if(j==13){count=2;}}}}}
            for(i=24;i>=11;i--){if(grid[i][3]!=0){if(grid[i][3]!=1){break;}else{for(j=1;j<=13;j++){if(grid[i--][3]!=j){break;}if(j==13){count=3;}}}}}
            for(i=24;i>=11;i--){if(grid[i][4]!=0){if(grid[i][4]!=1){break;}else{for(j=1;j<=13;j++){if(grid[i--][4]!=j){break;}if(j==13){count=4;}}}}}
            for(i=24;i>=11;i--){if(grid[i][5]!=0){if(grid[i][5]!=1){break;}else{for(j=1;j<=13;j++){if(grid[i--][5]!=j){break;}if(j==13){count=5;}}}}}               
            for(i=24;i>=11;i--){if(grid[i][6]!=0){if(grid[i][6]!=1){break;}else{for(j=1;j<=13;j++){if(grid[i--][6]!=j){break;}if(j==13){count=6;}}}}}               
            for(i=24;i>=11;i--){if(grid[i][7]!=0){if(grid[i][7]!=1){break;}else{for(j=1;j<=13;j++){if(grid[i--][7]!=j){break;}if(j==13){count=7;}}}}}
            if(count!=0)
            {
                for(i=24;i>=10;i--){if(grid[i][count]!=0){j=i;break;}}
                for(j=j;j>=i-12;j--){grid[j][count]=0;}
                score+=100;
            }
            if(grid[0][0]==0&&grid[0][1]==0&&grid[0][2]==0&&grid[0][3]==0&&grid[0][4]==0&&grid[0][5]==0&&grid[0][6]==0&&grid[0][7]==0)
            {
                System.out.println("You won the game!!");
                win++;
                System.exit(0);
            }

        }

    }
}
//for(i=24;i>=10;i--){if(grid[i][count]!=0){for(j=0;j<=12;j++){grid[i-j][count]=0;}}}
