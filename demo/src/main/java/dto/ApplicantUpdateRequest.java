package dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class ApplicantUpdateRequest {
    @Email
    private String email;

    @Size(min = 8, message = "password must be at least 8 characters")
    private String password; //optional: only set when changing password

    @Size(max = 32)
    private String phone;

    private String address;
    private String city;
    private String country;

    @Size(max = 1000)
    private String objectiveSummary;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getObjectiveSummary() {
        return objectiveSummary;
    }

    public void setObjectiveSummary(String objectiveSummary) {
        this.objectiveSummary = objectiveSummary;
    }
}
