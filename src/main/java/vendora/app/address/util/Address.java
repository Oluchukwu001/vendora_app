package vendora.app.address.util;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vendora.app.util.BaseEntity;

@Entity
@Table(name = "address")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address extends BaseEntity {
    private String country;
    private String state;
    private String LGA;
    private String town;
    private String zipcode;
    private String stateOfOrigin;
}
