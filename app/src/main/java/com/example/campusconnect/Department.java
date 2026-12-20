
package com.example.campusconnect;

public class Department {

    private String name;
    private String hod;
    private String phone;
    private String room;
    private String programmes;
    private String description;
    private String website;

    public Department(
            String name,
            String hod,
            String phone,
            String room,
            String programmes,
            String description,
            String website) {

        this.name = name;
        this.hod = hod;
        this.phone = phone;
        this.room = room;
        this.programmes = programmes;
        this.description = description;
        this.website = website;
    }

    public String getName() {
        return name;
    }

    public String getHod() {
        return hod;
    }

    public String getPhone() {
        return phone;
    }

    public String getRoom() {
        return room;
    }

    public String getProgrammes() {
        return programmes;
    }

    public String getDescription() {
        return description;
    }

    public String getWebsite() {
        return website;
    }
}
