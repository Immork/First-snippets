
public class SumRange
{
    public static void main(int Enter_the_starting_point_of_range,int Enter_the_ending_point_of_range)
        {
            int a,z,i,sum;
            a=Enter_the_starting_point_of_range;
            z=Enter_the_ending_point_of_range;
            i=a;
            sum=0;
            while(a<z+1)
                {
                    sum=sum+a;
                    a++;
                }
            System.out.println(sum);
        }

    
}
