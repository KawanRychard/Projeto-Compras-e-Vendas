package relatorios;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.util.List;
import model.ProdutoModel;

public class ProdutoRelatorio {

    private String nomeArquivo = "relatorioProduto.pdf";
    private String titulo = "Relatório de Produtos";
    private PDDocument doc;
    private PDPage pagina;
    private PDPageContentStream cs;
    private int numeroPagina = 0;

    public void gerarRelatorio(List<ProdutoModel> dados) {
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

    private void gerarTabela(List<ProdutoModel> dados) throws Exception {
        int y = 750;

        // Ajustes para melhor aproveitamento de largura
        final float margemEsquerda = 40f;
        final int fontSizeCab = 11;
        final int fontSize = 10;

        // Larguras em caracteres monoespaçados (Courier)
        final int wCodigo = 8;
        final int wNome = 40;
        final int wPreco = 10;   // sem o prefixo "R$ "
        final int wEstoque = 8;
        final int wStatus = 8;

        // Cabeçalho da tabela
        cs.beginText();
        cs.setFont(PDType1Font.COURIER_BOLD, fontSizeCab);
        cs.newLineAtOffset(margemEsquerda, y);
        String cabecalho = String.format("%-" + wCodigo + "s %-" + wNome + "s %" + wPreco + "s %" + wEstoque + "s %-" + wStatus + "s",
                "Código", "Nome", "Preço", "Estoque", "Status");
        cs.showText(cabecalho);
        cs.endText();

        cs.setFont(PDType1Font.COURIER, fontSize);
        for (ProdutoModel objModel : dados) {
            y -= 16;

            if (y < 50) {
                cs.close();
                gerarPagina();
                cs.setFont(PDType1Font.COURIER, fontSize);
                y = 750;
                // reimprime cabeçalho na nova página
                cs.beginText();
                cs.setFont(PDType1Font.COURIER_BOLD, fontSizeCab);
                cs.newLineAtOffset(margemEsquerda, y);
                cs.showText(cabecalho);
                cs.endText();
                cs.setFont(PDType1Font.COURIER, fontSize);
                y -= 16;
            }
            cs.beginText();
            cs.newLineAtOffset(margemEsquerda, y);

            String nome = objModel.getPro_nome() != null ? objModel.getPro_nome() : "";
            if (nome.length() > wNome) {
                nome = nome.substring(0, wNome);
            }
            String precoFmt = String.format("R$ %,.2f", objModel.getPro_preco());

            String linha = String.format("%-" + wCodigo + "d %-" + wNome + "s %" + wPreco + "s %" + wEstoque + "d %-" + wStatus + "s",
                    objModel.getPro_codigo(),
                    nome,
                    precoFmt,
                    objModel.getPro_estoque(),
                    objModel.getPro_ativo() == 1 ? "Ativo" : "Inativo");

            cs.showText(linha);
            cs.endText();
        }
    }

}
