package ControlStatements;

public class SwitchCase1 {
    public static void main(String[] args) {
        String day = "Monday";
        String result = "";

        result = switch(day){
            case "Saturday","Sunday"-> "6am";
            case "Monday"-> "8am";
            default->  "6am";
        };
        System.out.println(result);
    }
}
