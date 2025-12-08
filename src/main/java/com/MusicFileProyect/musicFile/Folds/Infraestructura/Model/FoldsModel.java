package com.MusicFileProyect.musicFile.Folds.Infraestructura.Model;

import com.MusicFileProyect.musicFile.Usuario.Infraestructura.Model.UserModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.UUID;

@Entity(name = "Folds")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoldsModel {

    @Id
    private UUID foldsId;

    @Column(length = 50, nullable = false)
    private String fold_name;

    @Column(nullable = false)
    private Date create_date;

    @ManyToOne
    @JoinColumn(name="userId")
    private UserModel userId;

    @ManyToOne
    @JoinColumn(name="foldId")
    private FoldsModel foldId;
}
