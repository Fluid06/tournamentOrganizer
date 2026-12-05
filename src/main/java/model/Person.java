package model;

import java.time.LocalDate;

public class Person {

    private int id;
    private Long gameUid;
    private String nickname;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate birthDate;
    private String nationality;

    public Person() {
    }

    public Person(int id, Long gameUid, String nickname, String firstName, String lastName,
                  String email, LocalDate birthDate, String nationality) {
        this.id = id;
        this.gameUid = gameUid;
        this.nickname = nickname;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.birthDate = birthDate;
        this.nationality = nationality;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Long getGameUid() {
        return gameUid;
    }

    public void setGameUid(Long gameUid) {
        this.gameUid = gameUid;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    @Override
    public String toString() {
        return id + " " + firstName + " " + lastName + " <" + email + ">";
    }
}
