package com.MusicFileProyect.musicFile.Usuario.Infraestructura.Model;

import com.MusicFileProyect.musicFile.Files.Infraestructura.Model.FilesModel;
import com.MusicFileProyect.musicFile.Folds.Infraestructura.Model.FoldsModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity(name="User")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserModel {

    @Id
    private UUID userId;

    @Column(length = 30, nullable = false)
    private String email;

    @Column(length = 50, nullable = false)
    private String password;

    @Column(length = 50, nullable = false)
    private String user_name;

    @OneToMany(mappedBy = "userId", cascade = CascadeType.ALL)
    private List<FoldsModel> folds;

    @OneToMany(mappedBy = "userId", cascade = CascadeType.ALL)
    private List<FilesModel> files;

}
