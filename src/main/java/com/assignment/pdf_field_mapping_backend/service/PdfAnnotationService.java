package com.assignment.pdf_field_mapping_backend.service;

import org.springframework.stereotype.Service;

import com.assignment.pdf_field_mapping_backend.entity.PdfAnnotationMapping;
import com.assignment.pdf_field_mapping_backend.repository.PdfAnnotationRepository;

import java.util.List;

@Service
public class PdfAnnotationService {

	private final PdfAnnotationRepository repository;

	public PdfAnnotationService(PdfAnnotationRepository repository) {
		this.repository = repository;
	}

	public PdfAnnotationMapping saveAnnotation(PdfAnnotationMapping annotation) {
		return repository.save(annotation);
	}

	public List<PdfAnnotationMapping> saveAllAnnotations(List<PdfAnnotationMapping> annotations) {
		return repository.saveAll(annotations);
	}

	public List<PdfAnnotationMapping> getAnnotationsByProcessAndForm(int processId, int formId) {
		return repository.findByProcessIdAndFormId(processId, formId);
	}
}
