
package in.kce.wad.model;

public class User {

    private int id;
    private String username;
    private String password;
    private String email;
    private String bloodGroup;
    private String lastDonation;
    private String city;
    private String phone;

    public User() {
    }

    public User(String username, String password,
                String email, String bloodGroup,
                String lastDonation, String city,
                String phone) {

        this.username = username;
        this.password = password;
        this.email = email;
        this.bloodGroup = bloodGroup;
        this.lastDonation = lastDonation;
        this.city = city;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getLastDonation() {
        return lastDonation;
    }

    public void setLastDonation(String lastDonation) {
        this.lastDonation = lastDonation;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
