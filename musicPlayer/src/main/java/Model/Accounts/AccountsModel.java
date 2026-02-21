package Model.Accounts;

import java.time.LocalDate;
import java.util.Date;

abstract public class AccountsModel {
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String phoneNumber;
    private LocalDate birthday;

    public AccountsModel(String username , String password , String fullName , String email , String phoneNumber , LocalDate birthDate){
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.birthday = birthDate;
    }

    public String getUsername(){
        return this.username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public String getPassword(){
        return this.password;
    }

    public void setPassword(String password){
        this.password = password;
    }
    public String getFullName(){
        return this.fullName;
    }

    public void setFullName(String fullName){
        this.fullName = fullName;
    }

    public String getEmail(){
        return this.email;
    }

    public void setEmail(String email){
        this.email = email;
    }
    public String getPhoneNumber(){
        return this.phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }
    public LocalDate getBirthday(){
        return this.birthday;
    }

    public void setBirthday(LocalDate birthday){
        this.birthday = birthday;
    }


    @Override
    public String toString(){
        return "\nUsername : " + username +
                "\nName : "+ fullName;
    }
}
