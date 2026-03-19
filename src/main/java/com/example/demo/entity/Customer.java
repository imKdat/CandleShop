package com.example.demo.entity;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class Customer {
    private int id;

    @NotEmpty(message = "Tên công ty không được để trống")
    private String name_company;

    @NotEmpty(message = "Địa chỉ không được để trống")
    private String address;

    @NotEmpty(message = "Thành phố không được để trống")
    private String city;

    private String region;

    @NotEmpty(message = "Mã bưu chính không được để trống")
    @Pattern(regexp = "\\d+", message = "Mã bưu chính chỉ được chứa số")
    @Size(min = 5, max = 10, message = "Mã bưu chính phải từ 5 đến 10 ký tự")
    private String zipcode;

    @NotEmpty(message = "Quốc gia không được để trống")
    private String country;

    public Customer() {}

    public Customer(int id, String name_company, String address, String city, String region, String zipcode, String country) {
        this.id = id;
        this.name_company = name_company;
        this.address = address;
        this.city = city;
        this.region = region;
        this.zipcode = zipcode;
        this.country = country;
    }

    // Getter và Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName_company() {
        return name_company;
    }

    public void setName_company(String name_company) {
        this.name_company = name_company;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getZipcode() {
        return zipcode;
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name_company='" + name_company + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", region='" + region + '\'' +
                ", zipcode='" + zipcode + '\'' +
                ", country='" + country + '\'' +
                '}';
    }
}
