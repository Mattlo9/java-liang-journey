public class CheckPoint5_2_3 {
    void main() {
        int x = 80000000;
        while (x < 0)
            x++;
        System.out.println("x is " + x);

    }

    // The output is nothing; 80000000 is never less than 0, so the loop becomes an infinite loop.
    // Well, I just noticed that the println expression is outside the loop xd 
}
