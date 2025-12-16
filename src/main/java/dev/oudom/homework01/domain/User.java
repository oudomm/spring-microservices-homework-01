package dev.oudom.homework01.domain;

import dev.oudom.homework01.domain.vo.Address;
import dev.oudom.homework01.domain.vo.Company;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "users")
public class User {

    @Id
    private String id;

    private String name;
    private String username;
    private Integer age;
    private String email;
    private String phoneNumber;
    private String password;
    private String website;
    private Address address;
    private Company company;
}
