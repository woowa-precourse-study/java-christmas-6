package christmas.exception;

public class Validator {

    public static void validateNotEmpty(String message){
        if (message==null || message.isBlank()){
            throw new IllegalArgumentException(ErrorMessage.NOT_EMPTY_VALUE.getMessage());
        }
    }


    public static int checkIntegerValue(String message){
        try{
            return Integer.parseInt(message);
        } catch(NumberFormatException e){
            throw new IllegalArgumentException(ErrorMessage.NOT_INTEGER_FORMAT.getMessage());
        }
    }

    public static void validateRangeOneToThirtyOne(int num){
        if (num<1 || num>31){
            throw new IllegalArgumentException(ErrorMessage.NOT_INTEGER_IN_RANGE.getMessage());
        }
    }



}
