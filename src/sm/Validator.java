package sm;

public class Validator {

    public static boolean isValid(Student s){

        if(s.id<=0)
            return false;

        if(s.name == null || s.name.length() < 3)
            return false;

        if(s.dob == null || s.dob.length() != 10)
            return false;

        if(!s.gender.equals("Male") && !s.gender.equals("Female"))
            return false;

        if(!s.phone.matches("\\d{10}"))
            return false;

        if(!s.email.matches("^\\S+@\\S+\\.\\S+$"))
            return false;

        if(s.address.length() < 5)
            return false;

        return true;
    }
}
