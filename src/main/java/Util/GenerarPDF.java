package Util;

import Modelo.CuentaCobro;
import Modelo.DetalleCuenta;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;

import java.io.File;
import com.itextpdf.layout.Document;
import com.itextpdf.kernel.colors.ColorConstants;

public class GenerarPDF {

    public void generar(CuentaCobro cuenta) {

        try {

            String ruta = System.getProperty("user.home")
                    + File.separator
                    + "Documents"
                    + File.separator
                    + "CuentaCobro_"
                    + cuenta.getNumeroCuenta()
                    + ".pdf";

            PdfWriter writer = new PdfWriter(ruta);

            PdfDocument pdf = new PdfDocument(writer);

            Document documento = new Document(pdf);

            //--------------------------------------------------------
            // TITULO
            //--------------------------------------------------------

            Paragraph titulo = new Paragraph("CUENTA DE COBRO")

                    .setBold()

                    .setFontSize(20)

                    .setTextAlignment(TextAlignment.CENTER);

            documento.add(titulo);

            documento.add(new Paragraph(" "));

            //--------------------------------------------------------
            // DATOS
            //--------------------------------------------------------

            documento.add(new Paragraph("Fecha: " + cuenta.getFecha()));

            documento.add(new Paragraph("Cuenta de Cobro: "
                    + cuenta.getNumeroCuenta()));

            documento.add(new Paragraph(" "));

            documento.add(new Paragraph("CLIENTE")
                    .setBold());

            documento.add(new Paragraph("Nombre: "
                    + cuenta.getCliente()));

            documento.add(new Paragraph("NIT: "
                    + cuenta.getNit()));

            documento.add(new Paragraph(" "));

            documento.add(new Paragraph("DEUDOR")
                    .setBold());

            documento.add(new Paragraph("Nombre: "
                    + cuenta.getDeudor()));

            documento.add(new Paragraph("C.C: "
                    + cuenta.getCedula()));

            documento.add(new Paragraph("Dirección: "
                    + cuenta.getDireccion()));

            documento.add(new Paragraph("Ciudad: "
                    + cuenta.getCiudad()));

            documento.add(new Paragraph(" "));

            //--------------------------------------------------------
            // TABLA
            //--------------------------------------------------------

            Table tabla = new Table(4);

            tabla.addHeaderCell(

                    new Cell().add(new Paragraph("Producto"))
                            .setBackgroundColor(ColorConstants.LIGHT_GRAY)

            );

            tabla.addHeaderCell(

                    new Cell().add(new Paragraph("Cantidad"))
                            .setBackgroundColor(ColorConstants.LIGHT_GRAY)

            );

            tabla.addHeaderCell(

                    new Cell().add(new Paragraph("Precio"))
                            .setBackgroundColor(ColorConstants.LIGHT_GRAY)

            );

            tabla.addHeaderCell(

                    new Cell().add(new Paragraph("Subtotal"))
                            .setBackgroundColor(ColorConstants.LIGHT_GRAY)

            );

            //--------------------------------------------------------
            // DETALLES
            //--------------------------------------------------------

            for (DetalleCuenta d : cuenta.getDetalles()) {

                tabla.addCell(d.getProducto().getNombre());

                tabla.addCell(String.valueOf(d.getCantidad()));

                tabla.addCell("$ "
                        + d.getProducto().getPrecioUnitario());

                tabla.addCell("$ "
                        + d.getSubtotal());

            }

            documento.add(tabla);

            documento.add(new Paragraph(" "));

            //--------------------------------------------------------
            // TOTAL
            //--------------------------------------------------------

            Paragraph total = new Paragraph(

                    "TOTAL: $ "
                    + cuenta.getTotal()

            );

            total.setBold();

            total.setFontSize(16);

            total.setTextAlignment(TextAlignment.RIGHT);

            documento.add(total);

            documento.close();

            System.out.println("PDF generado correctamente");

        } catch (Exception e) {

            System.out.println(e);

        }

    }

}