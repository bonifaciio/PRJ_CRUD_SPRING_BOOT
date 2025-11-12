package com.tecsup.demo.domain.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "auditorias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Auditoria {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "entidad")
    private String entidad;
    
    @Column(name = "id_recurso")
    private Long idRecurso;
    
    @Column(name = "fecha_hora")
    private LocalDateTime fechaHora;
    
    @Column(name = "usuario")
    private String usuario;
    
    @Column(name = "operacion")
    private String operacion;
    
    @Column(name = "transaccion_id")
    private String transaccionId;
    
    public Auditoria(String entidad, Long idRecurso, LocalDateTime fechaHora, String usuario, String operacion) {
        this.entidad = entidad;
        this.idRecurso = idRecurso;
        this.fechaHora = fechaHora;
        this.usuario = usuario;
        this.operacion = operacion;
        this.transaccionId = java.util.UUID.randomUUID().toString();
    }
}
