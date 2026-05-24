package re.bai3_ss8.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionCode;

    private Double amount;

    private String currency;

    private String type;

    public Transaction() {
    }

    public Transaction(String transactionCode,
                       Double amount,
                       String currency,
                       String type) {
        this.transactionCode = transactionCode;
        this.amount = amount;
        this.currency = currency;
        this.type = type;
    }

    // getter setter
}
