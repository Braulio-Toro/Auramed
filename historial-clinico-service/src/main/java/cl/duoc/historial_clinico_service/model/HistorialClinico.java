package cl.duoc.historial_clinico_service.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "historial_clinico")
@Data                // Genera getters, setters, toString, equals y hashCode
@AllArgsConstructor  // Genera constructor con todos los atributos
@NoArgsConstructor   // Genera constructor vacío (necesario para JPA)
@Builder             // Permite usar el patrón Builder
public class HistorialClinico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "paciente_id")
    private Long pacienteId;

    @Column(name = "medico_id")
    private Long medicoId;

    private String diagnostico;
    private LocalDate fecha;
}