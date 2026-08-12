package lk.techmart.core.model;

import jakarta.persistence.*;

import java.io.Serializable;


@Entity
@Table(name = "product")
public class Product implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "title", nullable = false, length = 50)
    String title;

    @Column(name = "description", nullable = false)
    String description;

    @Column(name = "price", nullable = false, length = 50)
    double price;

    @Column(name = "qty", nullable = false, length = 50)
    int qty;

    public Product() {
    }

    public Product(Long id, String title, String description, double price, int qty) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.qty = qty;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public int getQty() {
        return qty;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
}
