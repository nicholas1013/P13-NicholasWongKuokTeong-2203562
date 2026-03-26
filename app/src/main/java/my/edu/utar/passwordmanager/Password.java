package my.edu.utar.passwordmanager;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "passwords")
public class Password {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String siteName;
    public String username;
    public String password;
    public String extraPin;
    public String securityQuestion;
    public String securityAnswer;

    public Password() { } // Room needs this

    public Password(String siteName, String username, String password, String extraPin, String securityQuestion, String securityAnswer) {
        this.siteName = siteName;
        this.username = username;
        this.password = password;
        this.extraPin = extraPin;
        this.securityQuestion = securityQuestion;
        this.securityAnswer = securityAnswer;
    }

    public Password(int id, String siteName, String username, String password,
                    String extraPin, String securityQuestion, String securityAnswer) {
        this.id = id;
        this.siteName = siteName;
        this.username = username;
        this.password = password;
        this.extraPin = extraPin;
        this.securityQuestion = securityQuestion;
        this.securityAnswer = securityAnswer;
    }
}
