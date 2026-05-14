package cl.duoc.examenes_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "examenes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Examen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long pacienteId;

    private String tipoExamen;

    private String resultado;

    private String estado;
}