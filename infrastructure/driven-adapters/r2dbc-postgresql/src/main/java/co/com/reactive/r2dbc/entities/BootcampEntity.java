package co.com.reactive.r2dbc.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table(name = "BOOTCAMP")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BootcampEntity {

    @Id
    private Long id;

    @Column("nombre")
    private String name;

    @Column("descripcion")
    private String description;

    @Column("fecha_lanzamiento")
    private LocalDateTime dateLauncher;

    @Column("duracion")
    private Integer duration;

}