package cl.miprimerapi.demoapi.dto;

public class LoginRequestDTO {

    private String username;
    private String password;

    public LoginRequestDTO() {
        // constructor vacío obligatorio para Jackson
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
