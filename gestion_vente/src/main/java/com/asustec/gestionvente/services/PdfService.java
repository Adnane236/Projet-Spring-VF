package com.asustec.gestionvente.services;

import com.asustec.gestionvente.dto.ProduitPrixDTO;
import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class PdfService {

    public byte[] genererFacturePDF(ProduitPrixDTO produit, int quantite) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, baos);

            document.open();

            // --- POLICES ---
            Font fontTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, Color.DARK_GRAY);
            Font fontSubTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.GRAY);
            Font fontTableHead = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.WHITE);
            Font fontTableBody = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.BLACK);
            Font fontTotal = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, new Color(79, 70, 229));

            // --- HEADER ---
            PdfPTable headerTable = new PdfPTable(2);
            headerTable.setWidthPercentage(100);
            headerTable.setSpacingAfter(20f);

            // Gauche : Infos Entreprise
            PdfPCell cellLeft = new PdfPCell();
            cellLeft.setBorder(Rectangle.NO_BORDER);
            cellLeft.addElement(new Paragraph("ASUSTEC GESTION", fontTitle));
            cellLeft.addElement(new Paragraph("123 Avenue de l'Innovation", fontTableBody));
            cellLeft.addElement(new Paragraph("Casablanca, Maroc", fontTableBody));
            cellLeft.addElement(new Paragraph("contact@asustec.ma", fontTableBody));
            headerTable.addCell(cellLeft);

            // Droite : Infos Facture
            PdfPCell cellRight = new PdfPCell();
            cellRight.setBorder(Rectangle.NO_BORDER);
            cellRight.setHorizontalAlignment(Element.ALIGN_RIGHT);
            Paragraph pFacture = new Paragraph("FACTURE", fontTitle);
            pFacture.setAlignment(Element.ALIGN_RIGHT);
            cellRight.addElement(pFacture);
            
            String date = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());
            Paragraph pDate = new Paragraph("Date: " + date, fontTableBody);
            pDate.setAlignment(Element.ALIGN_RIGHT);
            cellRight.addElement(pDate);

            Paragraph pRef = new Paragraph("Réf: FACT-" + System.currentTimeMillis() % 100000, fontSubTitle);
            pRef.setAlignment(Element.ALIGN_RIGHT);
            cellRight.addElement(pRef);
            
            headerTable.addCell(cellRight);
            document.add(headerTable);

            document.add(new Paragraph(" ")); // Espacement

            // --- TABLEAU DES PRODUITS ---
            PdfPTable table = new PdfPTable(4); // 4 colonnes
            table.setWidthPercentage(100);
            table.setWidths(new float[]{4f, 2f, 2f, 2f}); // Largeurs relatives

            // En-tête du tableau
            String[] headers = {"Description du Produit", "Prix Unitaire", "Quantité", "Sous-total"};
            for (String h : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(h, fontTableHead));
                cell.setBackgroundColor(new Color(79, 70, 229));
                cell.setPadding(8f);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }

            // Ligne de données
            double total = produit.getPrixUnitaire() * quantite;

            // 1. Description
            PdfPCell cDesc = new PdfPCell(new Phrase(produit.getLibelle() + " (" + produit.getCode() + ")", fontTableBody));
            cDesc.setPadding(8f);
            table.addCell(cDesc);

            // 2. Prix
            PdfPCell cPrix = new PdfPCell(new Phrase(String.format("%.2f DH", produit.getPrixUnitaire()), fontTableBody));
            cPrix.setPadding(8f);
            cPrix.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(cPrix);

            // 3. Quantité
            PdfPCell cQty = new PdfPCell(new Phrase(String.valueOf(quantite), fontTableBody));
            cQty.setPadding(8f);
            cQty.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(cQty);

            // 4. Sous-total
            PdfPCell cSub = new PdfPCell(new Phrase(String.format("%.2f DH", total), fontTableBody));
            cSub.setPadding(8f);
            cSub.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(cSub);

            document.add(table);

            // --- RÉCAPITULATIF FINAL ---
            PdfPTable footerTable = new PdfPTable(2);
            footerTable.setWidthPercentage(40);
            footerTable.setHorizontalAlignment(Element.ALIGN_RIGHT);
            footerTable.setSpacingBefore(20f);

            PdfPCell cLabel = new PdfPCell(new Phrase("TOTAL À PAYER", fontTableHead));
            cLabel.setBackgroundColor(new Color(31, 41, 55));
            cLabel.setPadding(10f);
            footerTable.addCell(cLabel);

            PdfPCell cVal = new PdfPCell(new Phrase(String.format("%.2f DH", total), fontTotal));
            cVal.setPadding(10f);
            cVal.setHorizontalAlignment(Element.ALIGN_RIGHT);
            footerTable.addCell(cVal);

            document.add(footerTable);

            // --- PIED DE PAGE ---
            Paragraph footer = new Paragraph("\n\nMerci de votre confiance !\nCe document est généré électroniquement.", 
                    FontFactory.getFont(FontFactory.HELVETICA, 8, Color.GRAY));
            footer.setAlignment(Element.ALIGN_CENTER);
            document.add(footer);

            document.close();
            return baos.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Erreur PDF : " + e.getMessage(), e);
        }
    }
}
