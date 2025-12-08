package com.MusicFileProyect.musicFile.Usuario.Infraestructura.Repositories;

import com.MusicFileProyect.musicFile.Usuario.Infraestructura.Model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UsersRepository extends JpaRepository<UserModel, UUID> {
}
