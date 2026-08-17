package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "assets")
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String status; // AVAILABLE / LOANED
    private String location;

    @OneToMany(mappedBy = "asset", fetch = FetchType.EAGER)
    private List<Loan> loans;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public List<Loan> getLoans() { return loans; }
    public void setLoans(List<Loan> loans) { this.loans = loans; }

    public Loan getCurrentLoan() {
        if ("LOANED".equals(this.status) && loans != null && !loans.isEmpty()) {
            return loans.get(loans.size() - 1);
        }
        return null;
    }

    public String getLoanUserName() {
        Loan current = getCurrentLoan();
        return (current != null && current.getUser() != null) ? current.getUser().getName() : "-";
    }

    public LocalDate getReturnDeadline() {
        Loan current = getCurrentLoan();
        if (current != null && current.getLoanDate() != null && current.getPeriodDays() != null) {
            return current.getLoanDate().plusDays(current.getPeriodDays());
        }
        return null;
    }
}
