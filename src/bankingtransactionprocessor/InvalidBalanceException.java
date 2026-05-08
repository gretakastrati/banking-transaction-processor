package bankingtransactionprocessor;

public class InvalidBalanceException extends Exception {
    
    public InvalidBalanceException(String message){
        super(message);
    }

}
