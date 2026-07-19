package com.brahmam.user_registration_system.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "USERS")
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String gender;
    private String address;
    @Column(name = "mobile_number",unique = true,nullable = false)
    private String mobileNumber;
    @Column(name = "created_at")
    private LocalDateTime createdAt;


   public User()
   {

   }

   public User(Long id,String name,String gender,String address,String mobileNumber,LocalDateTime createdAt)
   {
       this.id = id;
       this.name = name;
       this.gender = gender;
       this.address = address;
       this.mobileNumber = mobileNumber;
       this.createdAt = createdAt;
   }

   @PrePersist
   public void prePersist()
   {
       this.createdAt = LocalDateTime.now();
   }

   public Long getId()
   {
       return id;
   }
    public void setId(Long id)
    {
        this.id = id;
    }

    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name = name;
    }

    public String getGender()
    {
        return gender;
    }
    public void setGender(String gender)
    {
        this.gender = gender;
    }

    public String getAddress()
    {
        return address;
    }
    public void setAddress(String address)
    {
        this.address = address;
    }

    public String getMobileNumber()
    {
        return mobileNumber;
    }
    public void setMobileNumber(String mobileNumber)
    {
        this.mobileNumber = mobileNumber;
    }

    public LocalDateTime getCreatedAt()
    {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt)
    {
        this.createdAt = createdAt;
    }


}
