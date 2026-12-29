/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.VendaController;
import controller.VendaProdutoController;
import controller.FormaPagtoController;
import controller.VendaPagtoController;
import controller.ClienteController;
import controller.UsuarioController;
import controller.ProdutoController;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import model.VendaModel;
import model.VendaProdutoModel;
import model.FormaPagtoModel;
import model.VendaPagtoModel;
import model.ClienteModel;
import model.ProdutoModel;

/**
 *
 * @author Kawan
 */
public class VendaView extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VendaView.class.getName());
    
    // Controllers
    private VendaController objVendaController;
    private VendaProdutoController objVendaProdutoController;
    private FormaPagtoController objFormaPagtoController;
    private VendaPagtoController objVendaPagtoController;
    private ClienteController objClienteController;
    private UsuarioController objUsuarioController;
    private ProdutoController objProdutoController;
    
    // Data arrays
    private ArrayList<VendaModel> arrayVenda;
    private ArrayList<VendaProdutoModel> arrayVendaProduto;
    private ArrayList<FormaPagtoModel> arrayFormaPagto;
    private ArrayList<VendaPagtoModel> arrayVendaPagto;
    
    // Table models
    private VendaTableModel mtbVenda;
    private VendaProdutoTableModel mtbVendaProduto;
    private FormaPagtoTableModel mtbFormaPagto;
    private VendaPagtoTableModel mtbVendaPagto;
    
    private String operacao;
    private VendaModel vendaAtual;

    /**
     * Creates new form VendaView
     */
    public VendaView() {
        initComponents();
        inicializar();
    }
    
    private void inicializar() {
        // Initialize controllers
        objVendaController = new VendaController();
        objVendaProdutoController = new VendaProdutoController();
        objFormaPagtoController = new FormaPagtoController();
        objVendaPagtoController = new VendaPagtoController();
        objClienteController = new ClienteController();
        objUsuarioController = new UsuarioController();
        objProdutoController = new ProdutoController();
        
        // Initialize arrays
        arrayVenda = new ArrayList<>();
        arrayVendaProduto = new ArrayList<>();
        arrayFormaPagto = new ArrayList<>();
        arrayVendaPagto = new ArrayList<>();
        
        // Add table listeners - will be implemented after checking component names
        configurarListeners();
        
        // Initialize VendaPagto table model
        mtbVendaPagto = new VendaPagtoTableModel(arrayVendaPagto);
        if (jTable3 != null) {
            jTable3.setModel(mtbVendaPagto);
            jTable3.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        }
        
        // Update button text for FormaPagto panel
        if (jButton2 != null) {
            jButton2.setText("Gravar");
        }
        
        // Initial query
        consultarVenda();
    }
    
    private void configurarListeners() {
        // Consulta de Vendas table listener
        if (jTable2 != null) {
            jTable2.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
                @Override
                public void valueChanged(ListSelectionEvent evt) {
                    if (evt.getValueIsAdjusting()) return;
                    int selecionado = jTable2.getSelectedRow();
                    if (selecionado >= 0 && arrayVenda != null && !arrayVenda.isEmpty()) {
                        vendaAtual = arrayVenda.get(selecionado);
                        mostrarVenda(vendaAtual);
                        carregarProdutosVenda(vendaAtual.getVda_codigo());
                        carregarVendaPagto(vendaAtual.getVda_codigo());
                    }
                }
            });
        }
        
        // VendaProduto buttons
        if (jButton3 != null) {
            jButton3.addActionListener(evt -> incluirProdutoVenda());
        }
        if (jButton4 != null) {
            jButton4.addActionListener(evt -> removerProdutoVenda());
        }
        // Produtos na Venda table listener: reflect selection into entry fields
        if (jTable1 != null) {
            jTable1.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
                @Override
                public void valueChanged(ListSelectionEvent evt) {
                    if (evt.getValueIsAdjusting()) return;
                    int selecionado = jTable1.getSelectedRow();
                    if (selecionado >= 0 && arrayVendaProduto != null && selecionado < arrayVendaProduto.size()) {
                        mostrarVendaProduto(arrayVendaProduto.get(selecionado));
                    }
                }
            });
        }
        
        // FormaPagto buttons
        if (jButton1 != null) {
            jButton1.addActionListener(evt -> consultarFormaPagto());
        }
        if (jButton2 != null) {
            jButton2.addActionListener(evt -> incluirVendaPagto());
        }
        
        // VendaPagto table listener: reflect selection into entry fields
        if (jTable3 != null) {
            jTable3.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
                @Override
                public void valueChanged(ListSelectionEvent evt) {
                    if (evt.getValueIsAdjusting()) return;
                    int selecionado = jTable3.getSelectedRow();
                    if (selecionado >= 0 && arrayVendaPagto != null && selecionado < arrayVendaPagto.size()) {
                        mostrarVendaPagto(arrayVendaPagto.get(selecionado));
                    }
                }
            });
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jToolBar1 = new javax.swing.JToolBar();
        btnPRIMEIRO = new javax.swing.JButton();
        btnANTERIOR = new javax.swing.JButton();
        btnPROXIMO = new javax.swing.JButton();
        btnULTIMO = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JToolBar.Separator();
        btnINCLUIR = new javax.swing.JButton();
        btnALTERAR = new javax.swing.JButton();
        btnEXCLUIR = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JToolBar.Separator();
        btnGRAVAR = new javax.swing.JButton();
        jSeparator3 = new javax.swing.JToolBar.Separator();
        btnIMPRIMIR = new javax.swing.JButton();
        jSeparator4 = new javax.swing.JToolBar.Separator();
        btnSAIR = new javax.swing.JButton();
        lblTitulo = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jSeparator5 = new javax.swing.JSeparator();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        lblCONS_CODIGO = new javax.swing.JLabel();
        edtCONS_CODIGO1 = new javax.swing.JTextField();
        edtCONS_CODIGO2 = new javax.swing.JTextField();
        lblCodigo2 = new javax.swing.JLabel();
        lblCONS_CODIGO1 = new javax.swing.JLabel();
        edtCONS_CODIGO3 = new javax.swing.JTextField();
        lblCONS_CODIGO2 = new javax.swing.JLabel();
        edtCONS_CODIGO4 = new javax.swing.JTextField();
        btnConsulta = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jTextField8 = new javax.swing.JTextField();
        jTextField9 = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jTextField10 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel6 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jTextField11 = new javax.swing.JTextField();
        jTextField12 = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jTextField13 = new javax.swing.JTextField();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jLabel20 = new javax.swing.JLabel();
        jTextField14 = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel21 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jToolBar1.setRollover(true);

        btnPRIMEIRO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/primeiro.png"))); // NOI18N
        btnPRIMEIRO.setText("Primeiro");
        btnPRIMEIRO.setFocusable(false);
        btnPRIMEIRO.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPRIMEIRO.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPRIMEIRO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPRIMEIROActionPerformed(evt);
            }
        });
        jToolBar1.add(btnPRIMEIRO);

        btnANTERIOR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/anterior.png"))); // NOI18N
        btnANTERIOR.setText("Anterior");
        btnANTERIOR.setFocusable(false);
        btnANTERIOR.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnANTERIOR.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnANTERIOR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnANTERIORActionPerformed(evt);
            }
        });
        jToolBar1.add(btnANTERIOR);

        btnPROXIMO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/proximo.png"))); // NOI18N
        btnPROXIMO.setText("Próximo");
        btnPROXIMO.setFocusable(false);
        btnPROXIMO.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPROXIMO.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPROXIMO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPROXIMOActionPerformed(evt);
            }
        });
        jToolBar1.add(btnPROXIMO);

        btnULTIMO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/ultimo.png"))); // NOI18N
        btnULTIMO.setText("Último");
        btnULTIMO.setFocusable(false);
        btnULTIMO.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnULTIMO.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnULTIMO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnULTIMOActionPerformed(evt);
            }
        });
        jToolBar1.add(btnULTIMO);

        jSeparator1.setSeparatorSize(new java.awt.Dimension(30, 30));
        jToolBar1.add(jSeparator1);

        btnINCLUIR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/novo.png"))); // NOI18N
        btnINCLUIR.setText("Novo");
        btnINCLUIR.setFocusable(false);
        btnINCLUIR.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnINCLUIR.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnINCLUIR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnINCLUIRActionPerformed(evt);
            }
        });
        jToolBar1.add(btnINCLUIR);

        btnALTERAR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/alterar.png"))); // NOI18N
        btnALTERAR.setText("Alterar");
        btnALTERAR.setFocusable(false);
        btnALTERAR.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnALTERAR.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnALTERAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnALTERARActionPerformed(evt);
            }
        });
        jToolBar1.add(btnALTERAR);

        btnEXCLUIR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/excluir.png"))); // NOI18N
        btnEXCLUIR.setText("Excluir");
        btnEXCLUIR.setFocusable(false);
        btnEXCLUIR.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEXCLUIR.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEXCLUIR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEXCLUIRActionPerformed(evt);
            }
        });
        jToolBar1.add(btnEXCLUIR);

        jSeparator2.setSeparatorSize(new java.awt.Dimension(30, 30));
        jToolBar1.add(jSeparator2);

        btnGRAVAR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/gravar.png"))); // NOI18N
        btnGRAVAR.setText("Gravar");
        btnGRAVAR.setFocusable(false);
        btnGRAVAR.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnGRAVAR.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnGRAVAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGRAVARActionPerformed(evt);
            }
        });
        jToolBar1.add(btnGRAVAR);

        jSeparator3.setSeparatorSize(new java.awt.Dimension(30, 30));
        jToolBar1.add(jSeparator3);

        btnIMPRIMIR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/imprimir.png"))); // NOI18N
        btnIMPRIMIR.setText("Imprimir");
        btnIMPRIMIR.setFocusable(false);
        btnIMPRIMIR.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnIMPRIMIR.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnIMPRIMIR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIMPRIMIRActionPerformed(evt);
            }
        });
        jToolBar1.add(btnIMPRIMIR);

        jSeparator4.setSeparatorSize(new java.awt.Dimension(30, 30));
        jToolBar1.add(jSeparator4);

        btnSAIR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/sair.png"))); // NOI18N
        btnSAIR.setText("Sair");
        btnSAIR.setFocusable(false);
        btnSAIR.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnSAIR.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnSAIR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSAIRActionPerformed(evt);
            }
        });
        jToolBar1.add(btnSAIR);

        lblTitulo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Cadastro de Vendas");

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel6.setText("Código");

        jLabel7.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel7.setText("Usu Código");

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel8.setText("Cli Código");

        jLabel9.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel9.setText("Valor");

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel10.setText("Desconto");

        jLabel11.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel11.setText("Total");

        jSeparator5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jTextField1.setEditable(false);

        jPanel4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        lblCONS_CODIGO.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblCONS_CODIGO.setText("Código");

        edtCONS_CODIGO1.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        edtCONS_CODIGO2.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        lblCodigo2.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblCodigo2.setText("à");

        lblCONS_CODIGO1.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblCONS_CODIGO1.setText("Quantidade");

        edtCONS_CODIGO3.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        lblCONS_CODIGO2.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblCONS_CODIGO2.setText("Total");

        edtCONS_CODIGO4.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        btnConsulta.setText("Consulta");
        btnConsulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultaActionPerformed(evt);
            }
        });

        btnLimpar.setText("Limpa");
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(lblCONS_CODIGO)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(edtCONS_CODIGO1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblCodigo2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(edtCONS_CODIGO2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblCONS_CODIGO1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(edtCONS_CODIGO3, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(lblCONS_CODIGO2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(edtCONS_CODIGO4)))
                .addGap(23, 23, 23)
                .addComponent(btnConsulta, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCONS_CODIGO)
                    .addComponent(edtCONS_CODIGO1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCodigo2)
                    .addComponent(edtCONS_CODIGO2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCONS_CODIGO1)
                    .addComponent(edtCONS_CODIGO3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCONS_CODIGO2)
                    .addComponent(edtCONS_CODIGO4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnConsulta)
                    .addComponent(btnLimpar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane3.setViewportView(jTable2);

        jPanel5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel16.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel16.setText("Produtos na Venda");

        jButton3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton3.setText("Incluir");

        jButton4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton4.setText("Remover");

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel1.setText("Pro Código");

        jLabel14.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel14.setText("Qtde");

        jLabel15.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel15.setText("Desconto");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(4, 4, 4)
                        .addComponent(jTextField8))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel16)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField10))
                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, 149, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton4)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel15)
                                .addComponent(jTextField10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel14))))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );

        jTabbedPane2.addTab("Consulta de Venda", jPanel2);

        jLabel17.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel17.setText("Código");

        jTextField11.setEditable(false);

        jLabel18.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel18.setText("Nome");

        jLabel19.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel19.setText("Ativo");

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane4.setViewportView(jTable3);

        jLabel20.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel20.setText("Valor");

        jPanel3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jButton1.setFont(new java.awt.Font("Tahoma", 0, 36)); // NOI18N
        jButton1.setText("Consultar");

        jButton2.setFont(new java.awt.Font("Tahoma", 0, 36)); // NOI18N
        jButton2.setText("Limpar");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 309, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 127, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jLabel21.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel21.setText("Venda_Pagto");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel19)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField13))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel18)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField12))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel17)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField11, javax.swing.GroupLayout.DEFAULT_SIZE, 281, Short.MAX_VALUE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel20)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField14)
                        .addGap(1, 1, 1))
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel21)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel21)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel17)
                            .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel18)
                            .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel19)
                            .addComponent(jTextField13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel20)
                            .addComponent(jTextField14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );

        jTabbedPane2.addTab("Forma Pagto", jPanel6);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTabbedPane2)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField3))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField1))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField2)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 8, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField6))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel6)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel7)
                                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel8)
                                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addComponent(jSeparator5)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane2)
                .addContainerGap())
        );

        jTabbedPane2.getAccessibleContext().setAccessibleName("Consulta de Venda");

        jTabbedPane1.addTab("Dados da Venda", jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 730, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPRIMEIROActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPRIMEIROActionPerformed
        if (arrayVenda.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Não Existem Vendas Cadastradas!");
        } else {
            jTable2.changeSelection(0, 0, false, false);
        }
    }//GEN-LAST:event_btnPRIMEIROActionPerformed

    private void btnANTERIORActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnANTERIORActionPerformed
        int selecionado = jTable2.getSelectedRow() - 1;
        if (selecionado >= 0) {
            jTable2.changeSelection(selecionado, 0, false, false);
        }
    }//GEN-LAST:event_btnANTERIORActionPerformed

    private void btnPROXIMOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPROXIMOActionPerformed
        int selecionado = jTable2.getSelectedRow() + 1;
        if (selecionado < arrayVenda.size()) {
            jTable2.changeSelection(selecionado, 0, false, false);
        }
    }//GEN-LAST:event_btnPROXIMOActionPerformed

    private void btnULTIMOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnULTIMOActionPerformed
        int selecionado = arrayVenda.size() - 1;
        jTable2.changeSelection(selecionado, 0, false, false);
    }//GEN-LAST:event_btnULTIMOActionPerformed

    private void btnINCLUIRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnINCLUIRActionPerformed
        // Clear table selection
        if (jTable2 != null) {
            jTable2.clearSelection();
        }
        
        // Clear all fields
        limpar();
        
        // Reset vendaAtual for new record
        vendaAtual = null;
        
        // Clear related tables
        arrayVendaProduto = new ArrayList<>();
        mtbVendaProduto = new VendaProdutoTableModel(arrayVendaProduto);
        if (jTable1 != null) {
            jTable1.setModel(mtbVendaProduto);
        }
        
        arrayVendaPagto = new ArrayList<>();
        mtbVendaPagto = new VendaPagtoTableModel(arrayVendaPagto);
        if (jTable3 != null) {
            jTable3.setModel(mtbVendaPagto);
        }
        
        // Make fields editable for new entry
        habilitarEdicao(true);
        
        // Set operation
        setOperacao("incluir");
        
        // Focus on first editable field
        jTextField2.requestFocus();
    }//GEN-LAST:event_btnINCLUIRActionPerformed

    private void btnALTERARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnALTERARActionPerformed
        // Check if a sale is selected
        if (vendaAtual == null || jTextField1.getText() == null || jTextField1.getText().trim().isEmpty() || "0".equals(jTextField1.getText())) {
            JOptionPane.showMessageDialog(null, "Selecione uma Venda para alterar!");
            return;
        }
        
        // Make fields editable
        habilitarEdicao(true);
        
        // Set operation
        setOperacao("alterar");
        
        // Focus on first editable field
        jTextField2.requestFocus();
    }//GEN-LAST:event_btnALTERARActionPerformed

    private void btnEXCLUIRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEXCLUIRActionPerformed
        // Check if a sale is selected
        if (vendaAtual == null || jTextField1.getText() == null || jTextField1.getText().trim().isEmpty() || "0".equals(jTextField1.getText())) {
            JOptionPane.showMessageDialog(null, "Selecione uma Venda para excluir!");
            return;
        }
        
        String mensagem;
        if (JOptionPane.showConfirmDialog(null, "Confirma Exclusão desta Venda?",
                "Confirmação", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            
            try {
                int vdaCodigo = Integer.parseInt(jTextField1.getText());
                
                // Remove dependências: pagamentos e produtos desta venda
                try {
                    ArrayList<VendaPagtoModel> depsPagto = objVendaPagtoController.consultar(" WHERE vda_codigo = " + vdaCodigo);
                    if (depsPagto != null) {
                        for (VendaPagtoModel v : depsPagto) {
                            objVendaPagtoController.excluir(v);
                        }
                    }
                } catch (Exception ignore) { }
                
                try {
                    ArrayList<VendaProdutoModel> depsProd = objVendaProdutoController.consultar(" WHERE vda_codigo = " + vdaCodigo);
                    if (depsProd != null) {
                        for (VendaProdutoModel v : depsProd) {
                            objVendaProdutoController.excluir(v);
                        }
                    }
                } catch (Exception ignore) { }
                
                // Agora exclui a venda
                VendaModel objVenda = new VendaModel();
                objVenda.setVda_codigo(vdaCodigo);
                objVendaController.excluir(objVenda);
                mensagem = "Venda Excluída com Sucesso";
                
                // Clear fields after successful deletion
                limpar();
                vendaAtual = null;
                
                // Clear related tables
                arrayVendaProduto = new ArrayList<>();
                mtbVendaProduto = new VendaProdutoTableModel(arrayVendaProduto);
                if (jTable1 != null) {
                    jTable1.setModel(mtbVendaProduto);
                }
                
                arrayVendaPagto = new ArrayList<>();
                mtbVendaPagto = new VendaPagtoTableModel(arrayVendaPagto);
                if (jTable3 != null) {
                    jTable3.setModel(mtbVendaPagto);
                }
                
            } catch (Exception ex) {
                mensagem = "Erro na Exclusão da Venda\n" + ex.getMessage();
                ex.printStackTrace();
            }
            JOptionPane.showMessageDialog(null, mensagem);
            consultarVenda();
        }
        setOperacao("");
    }//GEN-LAST:event_btnEXCLUIRActionPerformed

    private void btnGRAVARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGRAVARActionPerformed
        // Check if operation is set
        if (getOperacao() == null || getOperacao().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Selecione 'Novo' ou 'Alterar' antes de gravar!");
            return;
        }
        
        // Validate required fields
        if (jTextField2.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Informe o Código do Usuário!");
            jTextField2.requestFocus();
            return;
        }
        if (jTextField3.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Informe o Código do Cliente!");
            jTextField3.requestFocus();
            return;
        }
        if (jTextField4.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Informe o Valor!");
            jTextField4.requestFocus();
            return;
        }
        if (jTextField5.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Informe o Desconto! (Use 0 se não houver)");
            jTextField5.requestFocus();
            return;
        }
        
        String mensagem;
        if (JOptionPane.showConfirmDialog(null, "Confirma Gravação desta Venda?",
                "Confirmação", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            
            try {
                VendaModel objVenda = new VendaModel();
                
                if (getOperacao().equals("alterar")) {
                    objVenda.setVda_codigo(Integer.parseInt(jTextField1.getText()));
                }
                
                int usuCodigo = Integer.parseInt(jTextField2.getText());
                int cliCodigo = Integer.parseInt(jTextField3.getText());

                // Validate foreign keys exist - load all and filter to avoid HQL syntax issues
                try {
                    ArrayList<model.UsuarioModel> todosUsuarios = objUsuarioController.consultar("");
                    if (todosUsuarios == null) {
                        todosUsuarios = new ArrayList<>();
                    }
                    model.UsuarioModel usuario = todosUsuarios.stream()
                        .filter(u -> u.getUSU_CODIGO() != null && u.getUSU_CODIGO().equals(usuCodigo))
                        .findFirst()
                        .orElse(null);
                    if (usuario == null) {
                        JOptionPane.showMessageDialog(null, "Usuário não encontrado pelo código informado.");
                        jTextField2.requestFocus();
                        return;
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Erro ao validar usuário: " + ex.getMessage());
                    return;
                }
                
                try {
                    ArrayList<model.ClienteModel> todosClientes = objClienteController.consultar("");
                    if (todosClientes == null) {
                        todosClientes = new ArrayList<>();
                    }
                    model.ClienteModel cliente = todosClientes.stream()
                        .filter(c -> c.getCli_codigo() == cliCodigo)
                        .findFirst()
                        .orElse(null);
                    if (cliente == null) {
                        JOptionPane.showMessageDialog(null, "Cliente não encontrado pelo código informado.");
                        jTextField3.requestFocus();
                        return;
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Erro ao validar cliente: " + ex.getMessage());
                    return;
                }

                objVenda.setUsu_codigo(usuCodigo);
                objVenda.setCli_codigo(cliCodigo);
                objVenda.setVda_valor(Double.parseDouble(jTextField4.getText()));
                objVenda.setVda_desconto(Double.parseDouble(jTextField5.getText()));
                // Ensure date is set
                objVenda.setVda_data(LocalDate.now());
                
                // Calculate total
                double total = objVenda.getVda_valor() - objVenda.getVda_desconto();
                objVenda.setVda_total(total);
                // reflect total in UI field labeled "Total"
                jTextField6.setText(String.format("%.2f", total));
                
                objVendaController.gravar(objVenda, getOperacao());
                mensagem = "Dados Gravados com Sucesso";
                
                // If it was a new record, select the newly created one
                String operacaoAnterior = getOperacao(); // Save before resetting
                // Disable editing after save
                habilitarEdicao(false);
                setOperacao("");
                
                // Refresh the list to show the new/updated record
                consultarVenda();
                
                if ("incluir".equals(operacaoAnterior)) {
                    // Find the newly created record (highest ID)
                    if (arrayVenda != null && !arrayVenda.isEmpty()) {
                        int maxCodigo = 0;
                        int selectedIndex = 0;
                        for (int i = 0; i < arrayVenda.size(); i++) {
                            if (arrayVenda.get(i).getVda_codigo() > maxCodigo) {
                                maxCodigo = arrayVenda.get(i).getVda_codigo();
                                selectedIndex = i;
                            }
                        }
                        if (jTable2 != null) {
                            jTable2.changeSelection(selectedIndex, 0, false, false);
                        }
                    }
                } else if ("alterar".equals(operacaoAnterior)) {
                    // Select the updated record
                    if (arrayVenda != null && jTable2 != null) {
                        int codigoAtualizado = Integer.parseInt(jTextField1.getText());
                        for (int i = 0; i < arrayVenda.size(); i++) {
                            if (arrayVenda.get(i).getVda_codigo() == codigoAtualizado) {
                                jTable2.changeSelection(i, 0, false, false);
                                break;
                            }
                        }
                    }
                }
                
            } catch (Exception ex) {
                mensagem = "Erro na Gravação da Venda\n" + ex.getMessage();
                ex.printStackTrace();
            }
            JOptionPane.showMessageDialog(null, mensagem);
        }
    }//GEN-LAST:event_btnGRAVARActionPerformed

    private void btnIMPRIMIRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIMPRIMIRActionPerformed
        Exception retorno = objVendaController.imprimir();
        if (retorno != null) {
            JOptionPane.showMessageDialog(null, "Erro no Relatório de Vendas\n" + retorno.getMessage());
        }
    }//GEN-LAST:event_btnIMPRIMIRActionPerformed

    private void btnSAIRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSAIRActionPerformed
        dispose();
    }//GEN-LAST:event_btnSAIRActionPerformed

    private void btnConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultaActionPerformed
        consultarVenda();
    }//GEN-LAST:event_btnConsultaActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {                                         
        // Clear filter fields - adjust based on actual field names
        consultarVenda();
    }                                         

    // ===== HELPER METHODS =====
    private String getOperacao() {
        return operacao;
    }

    private void setOperacao(String operacao) {
        this.operacao = operacao;
    }

    private void limpar() {
        jTextField1.setText("0");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField5.setText("");
        jTextField6.setText("");
        jTextField8.setText("");
    }
    
    private void habilitarEdicao(boolean habilitar) {
        // jTextField1 (Código) is always read-only
        jTextField2.setEditable(habilitar);
        jTextField3.setEditable(habilitar);
        jTextField4.setEditable(habilitar);
        jTextField5.setEditable(habilitar);
        // jTextField6 (Total) is read-only - calculated field
        jTextField6.setEditable(false);
    }

    private void mostrarVenda(VendaModel objModel) {
        jTextField1.setText(String.valueOf(objModel.getVda_codigo()));
        jTextField2.setText(String.valueOf(objModel.getUsu_codigo()));
        jTextField3.setText(String.valueOf(objModel.getCli_codigo()));
        // Right-side fields: Valor, Desconto, Total
        jTextField4.setText(String.format("%.2f", objModel.getVda_valor()));
        jTextField5.setText(String.format("%.2f", objModel.getVda_desconto()));
        jTextField6.setText(String.format("%.2f", objModel.getVda_total()));
        
        // If not in edit mode, disable editing
        if (getOperacao() == null || getOperacao().isEmpty()) {
            habilitarEdicao(false);
        }
    }

    private void consultarVenda() {
        arrayVenda = objVendaController.consultar("");
        
        if (arrayVenda == null || arrayVenda.isEmpty()) {
            arrayVenda = new ArrayList<>();
        }
        
        mtbVenda = new VendaTableModel(arrayVenda);
        if (jTable2 != null) {
            jTable2.setModel(mtbVenda);
            jTable2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            
            if (!arrayVenda.isEmpty()) {
                jTable2.changeSelection(0, 0, false, false);
            }
        }
    }

    private void carregarProdutosVenda(int vdaCodigo) {
        String condicao = " WHERE vda_codigo = " + vdaCodigo;
        arrayVendaProduto = objVendaProdutoController.consultar(condicao);
        
        if (arrayVendaProduto == null) {
            arrayVendaProduto = new ArrayList<>();
        }
        
        mtbVendaProduto = new VendaProdutoTableModel(arrayVendaProduto);
        if (jTable1 != null) {
            jTable1.setModel(mtbVendaProduto);
            jTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            if (!arrayVendaProduto.isEmpty()) {
                jTable1.changeSelection(0, 0, false, false);
                mostrarVendaProduto(arrayVendaProduto.get(0));
            } else {
                // clear entry fields when there are no products
                jTextField8.setText("");
                jTextField9.setText("");
                jTextField10.setText("");
            }
        }
    }

    // ===== VENDAPRODUTO METHODS =====
    private void mostrarVendaProduto(VendaProdutoModel obj) {
        jTextField8.setText(String.valueOf(obj.getPro_codigo()));
        jTextField9.setText(String.format("%.2f", obj.getVep_qtde()));
        jTextField10.setText(String.format("%.2f", obj.getVep_desconto()));
    }
    private void incluirProdutoVenda() {
        if (vendaAtual == null) {
            JOptionPane.showMessageDialog(null, "Selecione uma Venda primeiro!");
            return;
        }
        
        try {
            VendaProdutoModel objVendaProduto = new VendaProdutoModel();
            objVendaProduto.setVda_codigo(vendaAtual.getVda_codigo());
            // Pro Código, Qtde, Desconto
            int proCodigo = Integer.parseInt(jTextField8.getText());
            double qtde = Double.parseDouble(jTextField9.getText());
            double desconto = Double.parseDouble(jTextField10.getText());

            objVendaProduto.setPro_codigo(proCodigo);
            objVendaProduto.setVep_qtde(qtde);
            objVendaProduto.setVep_desconto(desconto);

            // Buscar preço do produto pelo código informado
            double preco;
            ArrayList<model.ProdutoModel> produtos = objProdutoController.consultar(" WHERE pro_codigo = " + proCodigo);
            if (produtos != null && !produtos.isEmpty()) {
                preco = produtos.get(0).getPro_preco();
            } else {
                JOptionPane.showMessageDialog(null, "Produto não encontrado pelo código informado.");
                return;
            }
            objVendaProduto.setVep_preco(preco);
            
            // Calculate total
            double total = objVendaProduto.getVep_qtde() * objVendaProduto.getVep_preco() - objVendaProduto.getVep_desconto();
            objVendaProduto.setVep_total(total);
            
            objVendaProdutoController.gravar(objVendaProduto, "incluir");
            JOptionPane.showMessageDialog(null, "Produto adicionado à venda!");
            carregarProdutosVenda(vendaAtual.getVda_codigo());
            
            // Clear fields
            jTextField8.setText("");
            jTextField9.setText("");
            jTextField10.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao adicionar produto: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void removerProdutoVenda() {
        if (jTable1 == null || jTable1.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(null, "Selecione um produto para remover!");
            return;
        }
        
        if (JOptionPane.showConfirmDialog(null, "Confirma remoção deste produto?",
                "Confirmação", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            
            try {
                int selectedRow = jTable1.getSelectedRow();
                VendaProdutoModel objVendaProduto = arrayVendaProduto.get(selectedRow);
                
                objVendaProdutoController.excluir(objVendaProduto);
                JOptionPane.showMessageDialog(null, "Produto removido da venda!");
                carregarProdutosVenda(vendaAtual.getVda_codigo());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro ao remover produto: " + ex.getMessage());
            }
        }
    }

    // ===== FORMAPAGTO / VENDAPAGTO METHODS =====
    private void consultarFormaPagto() {
        // Show FormaPagto options in a dialog to select
        arrayFormaPagto = objFormaPagtoController.consultar("");
        
        if (arrayFormaPagto == null || arrayFormaPagto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Não existem Formas de Pagamento cadastradas!");
            return;
        }
        
        // Create a selection dialog
        mtbFormaPagto = new FormaPagtoTableModel(arrayFormaPagto);
        javax.swing.JTable tempTable = new javax.swing.JTable(mtbFormaPagto);
        tempTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        int result = JOptionPane.showConfirmDialog(null, 
            new javax.swing.JScrollPane(tempTable), 
            "Selecione a Forma de Pagamento",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION && tempTable.getSelectedRow() >= 0) {
            FormaPagtoModel selected = arrayFormaPagto.get(tempTable.getSelectedRow());
            mostrarFormaPagto(selected);
        }
    }
    
    private void mostrarFormaPagto(FormaPagtoModel obj) {
        jTextField11.setText(String.valueOf(obj.getFpg_codigo()));
        jTextField12.setText(obj.getFpg_nome());
        jTextField13.setText(obj.getFpg_ativo());
    }

    private void carregarVendaPagto(int vdaCodigo) {
        String condicao = " WHERE vda_codigo = " + vdaCodigo;
        arrayVendaPagto = objVendaPagtoController.consultar(condicao);
        
        if (arrayVendaPagto == null) {
            arrayVendaPagto = new ArrayList<>();
        }
        
        mtbVendaPagto = new VendaPagtoTableModel(arrayVendaPagto);
        if (jTable3 != null) {
            jTable3.setModel(mtbVendaPagto);
            jTable3.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            if (!arrayVendaPagto.isEmpty()) {
                jTable3.changeSelection(0, 0, false, false);
            }
        }
    }
    
    private void mostrarVendaPagto(VendaPagtoModel obj) {
        if (obj.getFormaPagto() != null) {
            jTextField11.setText(String.valueOf(obj.getFormaPagto().getFpg_codigo()));
            jTextField12.setText(obj.getFormaPagto().getFpg_nome());
            jTextField13.setText(obj.getFormaPagto().getFpg_ativo());
        } else {
            jTextField11.setText(String.valueOf(obj.getFpg_codigo()));
            jTextField12.setText("");
            jTextField13.setText("");
        }
        jTextField14.setText(String.format("%.2f", obj.getVdp_valor()));
    }
    
    private void incluirVendaPagto() {
        if (vendaAtual == null) {
            JOptionPane.showMessageDialog(null, "Selecione uma Venda primeiro!");
            return;
        }
        
        if (jTextField11.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Selecione uma Forma de Pagamento primeiro!\nClique em 'Consultar' para escolher.");
            return;
        }
        
        if (jTextField14.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Informe o Valor do pagamento!");
            return;
        }
        
        try {
            VendaPagtoModel objVendaPagto = new VendaPagtoModel();
            objVendaPagto.setVda_codigo(vendaAtual.getVda_codigo());
            objVendaPagto.setFpg_codigo(Integer.parseInt(jTextField11.getText()));
            objVendaPagto.setVdp_valor(Double.parseDouble(jTextField14.getText()));
            
            objVendaPagtoController.gravar(objVendaPagto, "incluir");
            JOptionPane.showMessageDialog(null, "Pagamento adicionado à venda!");
            carregarVendaPagto(vendaAtual.getVda_codigo());
            
            // Clear fields
            jTextField11.setText("");
            jTextField12.setText("");
            jTextField13.setText("");
            jTextField14.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao adicionar pagamento: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    
    private void removerVendaPagto() {
        if (jTable3 == null || jTable3.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(null, "Selecione um pagamento para remover!");
            return;
        }
        
        if (JOptionPane.showConfirmDialog(null, "Confirma remoção deste pagamento?",
                "Confirmação", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            
            try {
                int selectedRow = jTable3.getSelectedRow();
                VendaPagtoModel objVendaPagto = arrayVendaPagto.get(selectedRow);
                
                objVendaPagtoController.excluir(objVendaPagto);
                JOptionPane.showMessageDialog(null, "Pagamento removido da venda!");
                carregarVendaPagto(vendaAtual.getVda_codigo());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro ao remover pagamento: " + ex.getMessage());
            }
        }
    }
    
    private void limparFormaPagto() {
        jTextField11.setText("");
        jTextField12.setText("");
        jTextField13.setText("");
        jTextField14.setText("");
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VendaView().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnALTERAR;
    private javax.swing.JButton btnANTERIOR;
    private javax.swing.JButton btnConsulta;
    private javax.swing.JButton btnEXCLUIR;
    private javax.swing.JButton btnGRAVAR;
    private javax.swing.JButton btnIMPRIMIR;
    private javax.swing.JButton btnINCLUIR;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnPRIMEIRO;
    private javax.swing.JButton btnPROXIMO;
    private javax.swing.JButton btnSAIR;
    private javax.swing.JButton btnULTIMO;
    private javax.swing.JTextField edtCONS_CODIGO1;
    private javax.swing.JTextField edtCONS_CODIGO2;
    private javax.swing.JTextField edtCONS_CODIGO3;
    private javax.swing.JTextField edtCONS_CODIGO4;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JToolBar.Separator jSeparator1;
    private javax.swing.JToolBar.Separator jSeparator2;
    private javax.swing.JToolBar.Separator jSeparator3;
    private javax.swing.JToolBar.Separator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField13;
    private javax.swing.JTextField jTextField14;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JTextField jTextField9;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JLabel lblCONS_CODIGO;
    private javax.swing.JLabel lblCONS_CODIGO1;
    private javax.swing.JLabel lblCONS_CODIGO2;
    private javax.swing.JLabel lblCodigo2;
    private javax.swing.JLabel lblTitulo;
    // End of variables declaration//GEN-END:variables
}
