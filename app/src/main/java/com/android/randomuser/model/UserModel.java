package com.android.randomuser.model;

public class UserModel {

    private String email;
    private Name name;

    private Picture picture;

    public String getEmail() {
        return email;
    }

    public Name getName() {
        return name;
    }

    public Picture getPicture() {
        return picture;
    }

    public class Picture{
        private String large;

        public String getLarge() {
            return large;
        }
    }
    public class Name{
        private String first;
        private String last;

        public String getFullName() {
            return first + " " + last;
        }


    }
}
