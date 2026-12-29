package relatorios;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.util.List;
import model.VendaPagtoModel;

public class VendaPagtoRelatorio {

    private String nomeArquivo = "relatorioVendaPagto.pdf";
    private String titulo = "Relatório de Pagamentos de Vendas";
    private PDDocument doc;
    private PDPage pagina;
    private PDPageContentStream cs;
    private int numeroPagina = 0;

    public void gerarRelatorio(List<VendaPagtoModel> dados) {
        try {
            doc = new PDDocument();
            gerarPagina();
            gerarTabela(dados);

            cs.close();
            doc.save(nomeArquivo);
            doc.close();

            boolean aberto = AbrePDF.abrirPDF(nomeArquivo);

            if (aberto) {
                System.out.println("✅ PDF gerado e aberto com sucesso!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void gerarPagina() throws Exception {   
        pagina = new PDPage(PDRectangle.A4);
        doc.addPage(pagina);
        cs = new PDPageContentStream(doc, pagina);
        
        numeroPagina++;

        // Calcula a largura do texto para centralizar
        float larguraTexto = PDType1Font.HELVETICA_BOLD.getStringWidth(titulo) / 1000 * 18;
        float larguraPagina = pagina.getMediaBox().getWidth();
        float posicaoX = (larguraPagina - larguraTexto) / 2;

        cs.beginText();
        cs.setFont(PDType1Font.HELVETICA_BOLD, 12);
        cs.newLineAtOffset(500, 810);
        cs.showText("Página: " + numeroPagina);
        cs.endText();

        cs.beginText();
        cs.setFont(PDType1Font.HELVETICA_BOLD, 18);
        cs.newLineAtOffset(posicaoX, 800);
        cs.showText(titulo);
        cs.endText();
    }

    private void gerarTabela(List<VendaPagtoModel> dados) throws Exception {
        int y = 750;

        // Cabeçalho da tabela
        cs.beginText();
        cs.setFont(PDType1Font.COURIER_BOLD, 12);
        cs.newLineAtOffset(50, y);

        String cabecalho = String.format("%-10s %-15s %-35s %-15s",
                "Código",
                "Venda",
                "Forma Pagamento",
                "Valor");
        cs.showText(cabecalho);
        cs.endText();

        cs.setFont(PDType1Font.COURIER, 12);
        for (VendaPagtoModel objModel : dados) {
            y -= 18;

            if (y < 50) {
                cs.close();
                gerarPagina();
                cs.setFont(PDType1Font.COURIER, 12);
                y = 750;
            }
            cs.beginText();
            cs.newLineAtOffset(50, y);

            String formaPagto = objModel.getFormaPagto() != null ? objModel.getFormaPagto().getFpg_nome() : "";
            String linha = String.format("%-10d %-15d %-35s R$ %10.2f",
                    objModel.getVdp_codigo(),
                    objModel.getVda_codigo(),
                    formaPagto,
                    objModel.getVdp_valor());

            cs.showText(linha);
            cs.endText();
        }
    }

}
