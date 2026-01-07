package at.ac.tgm.entity;

import jakarta.persistence.*;import lombok.AllArgsConstructor;import lombok.Getter;import lombok.NoArgsConstructor;import lombok.Setter;

@Entity
@Table(name = "GROCERY_ITEM")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class GroceryItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer amount;

    @Column(nullable = false)
    private Boolean collected;
}