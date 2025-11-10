public class Crash {
    public static int RandomInt (int Min, int Max){//random number generator.
    return (int)(Math.random() * (Max - Min) + Min);//this is one of my most reused operations
    }
    public static void main(String[] args){

        for (int Crash = 0; Crash < 1;) {//dividing random numbers until I hit an error.

            int X = RandomInt(5, 20);
            int Y = RandomInt(0, 5);//setting up variables

            System.out.println(X + "/" + Y + " is equal to...");
//thanks to my teacher for the base of this loop.
            try {//checking for error
                int Z = X/Y;
                System.out.println(Z);
                System.out.println("Remainder " + (X-Z*Y));//I couldn't get modulus to work so I did it manually
            }

            catch (ArithmeticException e){//resolving error
                System.out.println(e);
                Crash++;//ending the loop
            }
            System.out.println();
            if (Crash < 1){//printing the status
                System.out.println("Looping.");
            }
            else {
                System.out.println("Terminating Loop.");
            }
            System.out.println();
        }
        //moving on
        int[]Array=new int[5];//creating an array and variables
        int Y = 0;
        int X = 0;
        for (int Crash = 0; Crash < 1;){//adds a random number to the next spot in the array until it is full.
            X = RandomInt(Y, Y+5);
            try {
               Array[Y]= X;
               System.out.println("Location " + Y + " was set to " + X);
            }
            catch (ArrayIndexOutOfBoundsException e){
                System.out.println(e);
                System.out.println("The limit of the array was reached");
                Crash++;//ending the loop
            }
            Y++;
            System.out.println();
            if (Crash < 1){//printing the status
                System.out.println("Looping.");
            }
            else {
                System.out.println("Terminating Loop.");
            }
            System.out.println();
        }
        for (int y=1; y<=5; y++){//prints the array
        int a=Array[y-1];
        System.out.println(a);
        }
        System.out.println();
    }
}
