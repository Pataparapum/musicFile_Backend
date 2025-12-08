package com.MusicFileProyect.musicFile.Files.Infraestructura.Model;

import com.MusicFileProyect.musicFile.Folds.Infraestructura.Model.FoldsModel;
import com.MusicFileProyect.musicFile.Usuario.Infraestructura.Model.UserModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.UUID;

@Entity(name = "files")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FilesModel {

    @Id
    private UUID fileId;

    @Column(length = 50, nullable = false)
    private String file_name;

    @Column(nullable = false)
    private Date create_date;

    @ManyToOne
    @JoinColumn(name = "foldId")
    private FoldsModel foldId;

    @ManyToOne
    @JoinColumn(name = "userId")
    private UserModel userId;
}
