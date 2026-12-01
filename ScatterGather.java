public class  ScatterGather 
{
    public static void main(String[] args) 
    {
        int data[] =
        {
            1,2,3,4,
            5,6,7,8,
            9,10,11,12,
            13,14,15,16
        };
        int result[] = new int[16];
        for(int i=0; i<data.length; i++) 
        {
            result[i] = data[i] * 2;
        }
        System.out.println("Final Gathered Array:");
        for(int i=0; i<result.length; i++) 
            {
            System.out.print(result[i] + " ");
        }
    }
}
