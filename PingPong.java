public class PingPong {
    public static void main(String[] args) 
    {
        int counter = 0;
        while(counter < 10) 
        {
            System.out.println("Process 0 sends : " + counter);
            counter++;
            System.out.println("Process 1 sends back: " + counter);
        }
        System.out.println("Communication Finished");
    }
}
