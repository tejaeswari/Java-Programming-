import java.util.*;
class InvalidAgeException extends Exception {
    public InvalidAgeException(String str) {
        super(str);
    }
}
class InputMismatchException  extends Exception {
    public InputMismatchException(String str) {
        super(str);
    }
}
public class excetionHandling_task3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try{
            if(age > 18){
                throw new InvalidAgeException("Eligible to vote");
            }
            else if(age < 18){
                throw new InvalidAgeException("Exception occurred: InvalidAgeException: Age is not valid to vote");
            }
            else{
                throw new InputMismatchException("An error occurred");
            }
            
        }
        catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
        catch(InputMismatchException e){
            System.out.println(e.getMessage());
        }
    }
}
