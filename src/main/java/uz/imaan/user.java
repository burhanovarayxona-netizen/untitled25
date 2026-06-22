package uz.imaan;

public class user {
    String FullName;
    String phoneNumber;
    String login;
    String  password;
    String gmail;
    boolean isActive;

    public user ( String FullName, String phoneNumber, String login,
                  String password, String gmail, boolean isActive){
        this.FullName= FullName;
        this.phoneNumber= phoneNumber;
        this.login= login;
        this.password= password;
        this.gmail= gmail;
        this.isActive= isActive;
    }

    public void userDates (){
        System.out.println(" FullName " + FullName + "    "+
        " phoneNumber " + phoneNumber + "    "+
                " login " + login + "    "+
                " password " + password + "     " +
                " gmail " + gmail + "    " +
                "  isActive " + isActive);
    }
}