package com.example.myapplication2.models;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;
import com.example.myapplication2.BR;

public class User extends BaseObservable {
    private String firstName;
    private String lastName;
    private String age; // Тепер це рядок

    public User(String firstName, String lastName, String age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    @Bindable
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
        notifyPropertyChanged(BR.firstName);
    }

    @Bindable
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        this.lastName = lastName;
        notifyPropertyChanged(BR.lastName);
    }

    @Bindable
    public String getAge() { return age; }
    public void setAge(String age) {
        this.age = age;
        notifyPropertyChanged(BR.age);
    }
}