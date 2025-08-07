package com.example.playconnect;

public class ReadWriteUserDetails
{

    private String fullName;
    private String dob;
    private String mobile;

    public ReadWriteUserDetails() {
        this.fullName = "";
        this.dob = "";
        this.mobile = "";
    }
    public ReadWriteUserDetails(String textFullName, String textDoB, String textMobile)
    {
        this.fullName = fullName;
        this.dob = dob;
        this.mobile = mobile;
    }
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}
