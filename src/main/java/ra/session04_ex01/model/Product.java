package ra.session04_ex01.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Product {
    private long id;
    private String productName;
    private double price;
    private int stock;
    private String description;
}
