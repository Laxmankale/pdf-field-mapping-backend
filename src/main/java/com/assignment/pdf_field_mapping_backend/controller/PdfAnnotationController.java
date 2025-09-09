package com.assignment.pdf_field_mapping_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.assignment.pdf_field_mapping_backend.entity.PdfAnnotationMapping;
import com.assignment.pdf_field_mapping_backend.service.PdfAnnotationService;

import java.util.List;

@RestController
@RequestMapping("/api/pdf-annotation-mappings")
public class PdfAnnotationController {

	private final PdfAnnotationService service;

	public PdfAnnotationController(PdfAnnotationService service) {
		this.service = service;
	}

	// Save multiple annotations
	@PostMapping("/bulk")
	public ResponseEntity<List<PdfAnnotationMapping>> saveAnnotations(
			@RequestBody List<PdfAnnotationMapping> annotations) {
		List<PdfAnnotationMapping> saved = service.saveAllAnnotations(annotations);
		return ResponseEntity.ok(saved);
	}

	// Fetch annotations for a process & form
	@PostMapping("/fetch")
	public ResponseEntity<List<PdfAnnotationMapping>> fetchAnnotations(@RequestBody FetchRequest request) {
		List<PdfAnnotationMapping> annotations = service.getAnnotationsByProcessAndForm(request.getProcessId(),
				request.getFormId());
		return ResponseEntity.ok(annotations);
	}

	// DTO for fetch request
	public static class FetchRequest {
		private int processId;
		private int formId;

		public int getProcessId() {
			return processId;
		}

		public void setProcessId(int processId) {
			this.processId = processId;
		}

		public int getFormId() {
			return formId;
		}

		public void setFormId(int formId) {
			this.formId = formId;
		}

	}
}