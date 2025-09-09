package com.assignment.pdf_field_mapping_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assignment.pdf_field_mapping_backend.entity.PdfAnnotationMapping;

@Repository
public interface PdfAnnotationRepository extends JpaRepository<PdfAnnotationMapping, Long> {

    List<PdfAnnotationMapping> findByProcessIdAndFormId(int processId, int formId);
}