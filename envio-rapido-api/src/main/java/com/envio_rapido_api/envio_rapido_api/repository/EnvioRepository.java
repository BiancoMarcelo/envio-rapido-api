package com.envio_rapido_api.envio_rapido_api.repository;

import com.envio_rapido_api.envio_rapido_api.controller.EnvioController;
import com.envio_rapido_api.envio_rapido_api.model.Envio;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnvioRepository extends JpaRepository <Envio, Long>{

    List<Envio> encontrarPorUsuario(Usuario usuario);
}
