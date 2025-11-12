package com.tecsup.demo.services;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.tecsup.demo.domain.entities.Alumno;
import com.tecsup.demo.domain.entities.Curso;
import com.tecsup.demo.domain.entities.Docente;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ExportService {

    // ===================== CURSOS =====================

    public byte[] exportCursosAsPDF(List<Curso> cursos) throws Exception {
        Document document = new Document();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        document.open();

        // Título
        com.itextpdf.text.Font titleFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 18, com.itextpdf.text.Font.BOLD, BaseColor.BLUE);
        Paragraph title = new Paragraph("Listado de Cursos", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph("\n"));

        // Tabla
        PdfPTable table = new PdfPTable(3);
        table.setWidthPercentage(100);

        com.itextpdf.text.Font headerFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 12, com.itextpdf.text.Font.BOLD, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(0, 212, 255);

        // Headers
        addTableHeader(table, "CÓDIGO", headerFont, headerColor);
        addTableHeader(table, "NOMBRES", headerFont, headerColor);
        addTableHeader(table, "CRÉDITOS", headerFont, headerColor);

        // Datos
        for (Curso curso : cursos) {
            table.addCell(String.valueOf(curso.getId()));
            table.addCell(curso.getNombre());
            table.addCell(String.valueOf(curso.getCreditos()));
        }

        document.add(table);
        document.close();
        return baos.toByteArray();
    }

    public byte[] exportCursosAsExcel(List<Curso> cursos) throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Cursos");

        // Header
        Row headerRow = sheet.createRow(0);
        CellStyle headerStyle = createHeaderStyle(workbook);

        Cell cell0 = headerRow.createCell(0);
        cell0.setCellValue("CÓDIGO");
        cell0.setCellStyle(headerStyle);

        Cell cell1 = headerRow.createCell(1);
        cell1.setCellValue("NOMBRES");
        cell1.setCellStyle(headerStyle);

        Cell cell2 = headerRow.createCell(2);
        cell2.setCellValue("CRÉDITOS");
        cell2.setCellStyle(headerStyle);

        // Datos
        int rowNum = 1;
        for (Curso curso : cursos) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(curso.getId());
            row.createCell(1).setCellValue(curso.getNombre());
            row.createCell(2).setCellValue(curso.getCreditos());
        }

        // Ajustar ancho
        sheet.setColumnWidth(0, 5000);
        sheet.setColumnWidth(1, 8000);
        sheet.setColumnWidth(2, 5000);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();
        return baos.toByteArray();
    }

    // ===================== DOCENTES =====================

    public byte[] exportDocentesAsPDF(List<Docente> docentes) throws Exception {
        Document document = new Document();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        document.open();

        // Título
        com.itextpdf.text.Font titleFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 18, com.itextpdf.text.Font.BOLD, BaseColor.BLUE);
        Paragraph title = new Paragraph("Listado de Docentes", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph("\n"));

        // Tabla
        PdfPTable table = new PdfPTable(4);
        table.setWidthPercentage(100);

        com.itextpdf.text.Font headerFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 12, com.itextpdf.text.Font.BOLD, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(125, 42, 232);

        // Headers
        addTableHeader(table, "CÓDIGO", headerFont, headerColor);
        addTableHeader(table, "NOMBRES", headerFont, headerColor);
        addTableHeader(table, "EMAIL", headerFont, headerColor);
        addTableHeader(table, "ESPECIALIDAD", headerFont, headerColor);

        // Datos
        for (Docente docente : docentes) {
            table.addCell(String.valueOf(docente.getId()));
            table.addCell(docente.getNombre());
            table.addCell(docente.getEmail());
            table.addCell(docente.getEspecialidad());
        }

        document.add(table);
        document.close();
        return baos.toByteArray();
    }

    public byte[] exportDocentesAsExcel(List<Docente> docentes) throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Docentes");

        // Header
        Row headerRow = sheet.createRow(0);
        CellStyle headerStyle = createHeaderStyle(workbook);

        String[] headers = {"CÓDIGO", "NOMBRES", "EMAIL", "ESPECIALIDAD"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // Datos
        int rowNum = 1;
        for (Docente docente : docentes) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(docente.getId());
            row.createCell(1).setCellValue(docente.getNombre());
            row.createCell(2).setCellValue(docente.getEmail());
            row.createCell(3).setCellValue(docente.getEspecialidad());
        }

        // Ajustar ancho
        for (int i = 0; i < 4; i++) {
            sheet.setColumnWidth(i, 6000);
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();
        return baos.toByteArray();
    }

    // ===================== ALUMNOS =====================

    public byte[] exportAlumnosAsPDF(List<Alumno> alumnos) throws Exception {
        Document document = new Document();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        document.open();

        // Título
        com.itextpdf.text.Font titleFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 18, com.itextpdf.text.Font.BOLD, BaseColor.BLUE);
        Paragraph title = new Paragraph("Listado de Alumnos", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph("\n"));

        // Tabla
        PdfPTable table = new PdfPTable(4);
        table.setWidthPercentage(100);

        com.itextpdf.text.Font headerFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 12, com.itextpdf.text.Font.BOLD, BaseColor.WHITE);
        BaseColor headerColor = new BaseColor(255, 0, 110);

        // Headers
        addTableHeader(table, "CÓDIGO", headerFont, headerColor);
        addTableHeader(table, "NOMBRES", headerFont, headerColor);
        addTableHeader(table, "EMAIL", headerFont, headerColor);
        addTableHeader(table, "CARRERA", headerFont, headerColor);

        // Datos
        for (Alumno alumno : alumnos) {
            table.addCell(String.valueOf(alumno.getId()));
            table.addCell(alumno.getNombre());
            table.addCell(alumno.getEmail());
            table.addCell(alumno.getCarrera());
        }

        document.add(table);
        document.close();
        return baos.toByteArray();
    }

    public byte[] exportAlumnosAsExcel(List<Alumno> alumnos) throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Alumnos");

        // Header
        Row headerRow = sheet.createRow(0);
        CellStyle headerStyle = createHeaderStyle(workbook);

        String[] headers = {"CÓDIGO", "NOMBRES", "EMAIL", "CARRERA"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // Datos
        int rowNum = 1;
        for (Alumno alumno : alumnos) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(alumno.getId());
            row.createCell(1).setCellValue(alumno.getNombre());
            row.createCell(2).setCellValue(alumno.getEmail());
            row.createCell(3).setCellValue(alumno.getCarrera());
        }

        // Ajustar ancho
        for (int i = 0; i < 4; i++) {
            sheet.setColumnWidth(i, 6000);
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();
        return baos.toByteArray();
    }

    // ===================== HELPERS =====================

    private void addTableHeader(PdfPTable table, String text, com.itextpdf.text.Font font, BaseColor bgColor) {
        PdfPCell cell = new PdfPCell(new Paragraph(text, font));
        cell.setBackgroundColor(bgColor);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setPadding(10);
        table.addCell(cell);
    }

    private CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        org.apache.poi.ss.usermodel.Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }
}
