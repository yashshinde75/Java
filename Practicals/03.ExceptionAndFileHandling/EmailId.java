class InvalidUsernameException extends Exception{
    public InvalidUsernameException(String message){
        super(message);
    }
}

class InvalidPasswordException extends Exception{
    public InvalidPasswordException(String message){
        super(message);
    }
}

public class EmailId{
    String username;
    String password;

    EmailId(){
        username="";
        password="";
    }

    EmailId(String username,String password) throws InvalidUsernameException,InvalidPasswordException{
        if(!username.contains("@")||!username.contains(".")){
            throw new InvalidUsernameException("Invalid Email Username!!Should contain @ and .");
        }

        if(password.length()<6){
            throw new InvalidPasswordException("Password should not be less than 6 characters");
        }
        
        this.username = username;
        this.password = password;
    }

    void display() {
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }

    public static void main(String arg[]){
        try{
            String username = arg[0];
            String password = arg[1];

            EmailId e = new EmailId(username,password);
            System.out.println("Email ID created successfully!");
            e.display();
        }
        catch (InvalidUsernameException e) {
            System.out.println(e.getMessage());
        } 
        catch (InvalidPasswordException e) {
            System.out.println(e.getMessage());
        }
    }
}