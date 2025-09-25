package deso01.entity;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "author")
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int author_id;

    @Column(length = 100, nullable = false)
    private String author_name;

    private Date date_of_birth;

    @ManyToMany(mappedBy = "authors")
    private List<Book> books = new ArrayList<>();

    public Author() {}

    // Getter & Setter
    public int getAuthor_id() { return author_id; }
    public void setAuthor_id(int author_id) { this.author_id = author_id; }

    public String getAuthor_name() { return author_name; }
    public void setAuthor_name(String author_name) { this.author_name = author_name; }

    public Date getDate_of_birth() { return date_of_birth; }
    public void setDate_of_birth(Date date_of_birth) { this.date_of_birth = date_of_birth; }

    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> books) { this.books = books; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Author)) return false;
        return author_id == ((Author) o).author_id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(author_id);
    }
}
