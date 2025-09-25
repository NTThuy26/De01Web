package deso01.entity;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.*;

@Entity
@Table(name = "Users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 50, nullable = false, unique = true)
    private String email;

    @Column(length = 50, nullable = false)
    private String fullname;

    private int phone;

    @Column(length = 32, nullable = false)
    private String passwd;

    @Temporal(TemporalType.TIMESTAMP)
    private Date signup_date;

    @Temporal(TemporalType.TIMESTAMP)
    private Date last_login;

    private boolean admin;

    @OneToMany(mappedBy = "user")
    private Set<Rating> ratings = new HashSet<>();

    public User() {}

    public User(int id, String email, int phone, String passwd, Date signup_date, boolean admin) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.passwd = passwd;
        this.signup_date = signup_date;
        this.admin = admin;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }

    public int getPhone() { return phone; }
    public void setPhone(int phone) { this.phone = phone; }

    public String getPasswd() { return passwd; }
    public void setPasswd(String passwd) { this.passwd = passwd; }

    public Date getSignup_date() { return signup_date; }
    public void setSignup_date(Date signup_date) { this.signup_date = signup_date; }

    public Date getLast_login() { return last_login; }
    public void setLast_login(Date last_login) { this.last_login = last_login; }

    public boolean isAdmin() { return admin; }
    public void setAdmin(boolean admin) { this.admin = admin; }

    public Set<Rating> getRatings() { return ratings; }
    public void setRatings(Set<Rating> ratings) { this.ratings = ratings; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        return id == ((User) o).id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
