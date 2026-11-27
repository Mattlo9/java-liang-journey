public class CheckPoint5_2_2 {
    void main() {
        // int i = 1;
        // while (i < 10) {
        //     if (i % 2 == 0) {
        //         System.out.println(i);
        //     }
        // }

        //it repeates 10 times
        //Okay, I was wrong, the loop repeats infinitely because there's no increment for the variable i, and I just noticed that even if there were one, the loop would repeat 9 times xd"
        
        // int i = 1;
        // while (i < 10) {
        //     if (i % 2 == 0)
        //         System.out.println(i++);
        // }

        // I think it repeats 9 times, even though the increment for i is inside the println expression.
        // Okay, so I was wrong again xd. Turns out the loop repeats infinitely because the increment for i is inside the println expression; on the first iteration, execution never reaches the increment, so it never runs.
        
        int i = 1;
        while (i < 10)
            if((i++) % 2 == 0)
                System.out.println(i);

       //It repeats infinitely
       // Well, I was wrong, but I immediately figured out why: on the first iteration the condition is false, so the loop repeats again; now i equals 2 (it's a post-increment expression), so the loop runs 9 times, even though it only prints 4 times. 

        
    }
}