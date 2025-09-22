package com.ecom.productCatalog.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;

//    @OneToMany
//    What: Yeh bolta hai ki ek Category ke multiple Products ho sakte hain.
//    How: DB me relation to Product table ke category_id column se banega (foreign key Product side pe hoti hai).
//    mappedBy = "category"
//    What: Yeh specify karta hai ki relation ka owning side Product entity hai, jaha category field hai.
//    Why: Taaki duplicate foreign key column na bane.
//    How: Hibernate ko bol diya ki Product class me category field already foreign key maintain karti hai, so Category side me extra column create na kare.
//    cascade = CascadeType.ALL
//    What: Agar category me koi change hoga (save, delete, update), to uske related products pe bhi wohi operation apply hoga.
//    Why: Suppose tu ek category delete karega → uske sare products bhi delete ho jaye (maintain consistency).
//    How: Hibernate internally related entities par bhi same operation run karta hai.
//    fetch = FetchType.LAZY
//    What: Lazy loading ka matlab hai ki jab tu category fetch karega, tab uske products turant load nahi honge.
//    Why: Performance ke liye. Agar tujhe sirf category ka naam chahiye to unnecessary products query na chale.
//    How: Jab tu category.getProducts() call karega, tab Hibernate DB query chalayega products ke liye.
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<Product> products;


}
