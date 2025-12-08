package com.MusicFileProyect.musicFile.Folds.Infraestructura.Repositories;

import com.MusicFileProyect.musicFile.Folds.Infraestructura.Model.FoldsModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FoldsRepository extends JpaRepository<FoldsModel, UUID> {
}
