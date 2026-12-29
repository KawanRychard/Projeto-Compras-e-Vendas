package relatorios;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.util.List;
import model.FornecedorModel;

public class FornecedorRelatorio {

    private String nomeArquivo = "relatorioFornecedor.pdf";
    private String titulo = "Relatório de Fornecedores";
    private PDDocument doc;
    private PDPage pagina;
    private PDPageContentStream cs;
    private int numeroPagina = 0;

    public void gerarRelatorio(List<FornecedorModel> dados) {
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
        // Landscape orientation (A4 rotated)
        pagina = new PDPage(new PDRectangle(PDRectangle.A4.getHeight(), PDRectangle.A4.getWidth()));
        doc.addPage(pagina);
        cs = new PDPageContentStream(doc, pagina);
        
        numeroPagina++;

        // Calcula a largura do texto para centralizar
        float larguraTexto = PDType1Font.HELVETICA_BOLD.getStringWidth(titulo) / 1000 * 18;
        float larguraPagina = pagina.getMediaBox().getWidth();
        float posicaoX = (larguraPagina - larguraTexto) / 2;

        cs.beginText();
        cs.setFont(PDType1Font.HELVETICA_BOLD, 12);
        cs.newLineAtOffset(larguraPagina - 100, 570);
        cs.showText("Página: " + numeroPagina);
        cs.endText();

        cs.beginText();
        cs.setFont(PDType1Font.HELVETICA_BOLD, 18);
        cs.newLineAtOffset(posicaoX, 560);
        cs.showText(titulo);
        cs.endText();
    }

    private void gerarTabela(List<FornecedorModel> dados) throws Exception {
        int y = 520;

        // Cabeçalho da tabela
        cs.beginText();
        cs.setFont(PDType1Font.COURIER_BOLD, 10);
        cs.newLineAtOffset(30, y);

        String cabecalho = String.format("%-8s %-35s %-20s %-16s %-25s %-4s",
                "Código",
                "Nome",
                "CPF/CNPJ",
                "Telefone",
                "Cidade",
                "UF");
        cs.showText(cabecalho);
        cs.endText();

        cs.setFont(PDType1Font.COURIER, 10);
        for (FornecedorModel objModel : dados) {
            y -= 15;

            if (y < 50) {
                cs.close();
                gerarPagina();
                cs.setFont(PDType1Font.COURIER, 10);
                y = 520;
            }
            cs.beginText();
            cs.newLineAtOffset(30, y);

            String nomePessoa = objModel.getPessoa() != null ? objModel.getPessoa().getPes_nome() : "";
            String cpfCnpj = objModel.getPessoa() != null ? objModel.getPessoa().getPes_cpfCnpj() : "";
            String telefone = objModel.getPessoa() != null ? objModel.getPessoa().getPes_fone1() : "";
            String cidade = objModel.getPessoa() != null ? objModel.getPessoa().getPes_cidade() : "";
            String uf = objModel.getPessoa() != null ? objModel.getPessoa().getPes_uf() : "";
            
            String linha = String.format("%-8d %-35s %-20s %-16s %-25s %-4s",
                    objModel.getFor_codigo(),
                    nomePessoa.length() > 35 ? nomePessoa.substring(0, 35) : nomePessoa,
                    cpfCnpj != null ? cpfCnpj : "",
                    telefone != null ? telefone : "",
                    cidade != null && cidade.length() > 25 ? cidade.substring(0, 25) : (cidade != null ? cidade : ""),
                    uf != null ? uf : "");

            cs.showText(linha);
            cs.endText();
        }
    }

}
