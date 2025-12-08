package com.MusicFileProyect.musicFile.Files.Infraestructura.Repositories;

import com.MusicFileProyect.musicFile.Files.Infraestructura.Model.FilesModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FilesRepository extends JpaRepository<FilesModel, UUID> {
}
