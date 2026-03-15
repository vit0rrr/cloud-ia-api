package com.vitor.cloud_ia_api.repository;

import com.vitor.cloud_ia_api.model.Documento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentoRepository extends JpaRepository<Documento, Long> {}