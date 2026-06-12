package com.deva.blog.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {
    private Integer id;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 3, max = 25, message = "Name must be between 3 and 25 characters")
    private String name;

    @Email(message = "Email is not valid")
    @NotEmpty(message = "Email cannot be empty")
    private String email;

    @NotEmpty(message = "Password cannot be empty")
    @Size(min = 6, message = "Password must be atleast 6 characters")
    private String password;

    @NotEmpty(message = "About cannot be empty")
    private String about;
}
//- DTO (Data Transfer Object) carries data between API and client
//- Keeps Entity (DB layer) separate from what client sends/receives
//- Prevents exposing sensitive DB fields like hashed passwords
//- Entity has JPA annotations, relations, internal fields — DTO stays clean
//- DTO lets you control validation on incoming data (e.g. @NotEmpty, @Email)
//- Same fields now, but DTO and Entity will grow differently over time
//- Flow: Client <-> DTO <-> Service (converts) <-> Entity <-> Database
//- Never return Entity directly from API — always convert to DTO first
