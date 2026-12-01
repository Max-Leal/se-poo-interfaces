package formularios;

import DAO.LocalDao;
import entidades.Local;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Locais extends javax.swing.JFrame {

    private Integer idEditando = null;

    public Locais() {
        initComponents();
        configurarMascaras();
        preencherTabela();
    }

    private void configurarMascaras() {
        try {
            javax.swing.text.MaskFormatter maskCelular = new javax.swing.text.MaskFormatter("(##) #####-####");
            maskCelular.setPlaceholderCharacter('_');
            celularRespField.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(maskCelular));
        } catch (java.text.ParseException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void preencherTabela() {
        DefaultTableModel modelo = (DefaultTableModel) tabelaLocais.getModel();
        modelo.setRowCount(0);

        LocalDao dao = new LocalDao();
        List<Local> lista = dao.consultar();
        for (Local l : lista) {
            modelo.addRow(new Object[]{
                l.getId(),
                l.getNome(),
                l.getEndereco(),
                l.getNomeResponsavel(),
                l.getCelularResponsavel(),
                l.getEmailResponsavel()
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        nomeField = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        enderecoField = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        nomeRespField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        celularRespField = new javax.swing.JFormattedTextField();
        jLabel8 = new javax.swing.JLabel();
        emailRespField = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        buscarPorId = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelaLocais = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        deletarPorId = new javax.swing.JButton();
        alterarPorId = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de Locais");

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("Nome:");
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("Endereço:");
        enderecoField.setToolTipText("Ex: Rua Exemplo, 123 - Centro");
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("Responsável:");
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("Celular Resp.:");
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setText("Email Resp.:");

        jButton1.setText("Gravar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Cadastro de Local");

        jPanel1.setBackground(new java.awt.Color(220, 220, 220));

        jTextField1.setToolTipText("Buscar por ID");

        buscarPorId.setText("Buscar");
        buscarPorId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarPorIdActionPerformed(evt);
            }
        });

        tabelaLocais.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "id", "nome", "endereço", "responsável", "celular", "email"
            }
        ));
        jScrollPane2.setViewportView(tabelaLocais);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Buscar local");

        deletarPorId.setText("DeletarId");
        deletarPorId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletarPorIdActionPerformed(evt);
            }
        });

        alterarPorId.setText("AlterarId");
        alterarPorId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                alterarPorIdActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(13, 13, 13)
                        .addComponent(buscarPorId)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(deletarPorId)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(alterarPorId)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buscarPorId)
                    .addComponent(deletarPorId)
                    .addComponent(alterarPorId))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nomeField, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(enderecoField, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nomeRespField, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(celularRespField, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(emailRespField, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1))))
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(nomeField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(enderecoField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(nomeRespField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(celularRespField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(emailRespField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addComponent(jButton1)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (nomeField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "O nome do local deve ser informado");
            return;
        }

        Local lc = new Local();
        lc.setNome(nomeField.getText().trim());
        lc.setEndereco(enderecoField.getText().trim());
        lc.setNomeResponsavel(nomeRespField.getText().trim());
        lc.setCelularResponsavel(celularRespField.getText().trim());
        lc.setEmailResponsavel(emailRespField.getText().trim());

        LocalDao dao = new LocalDao();

        if (idEditando == null) {
            dao.inserir(lc);
            JOptionPane.showMessageDialog(rootPane, "Local cadastrado com sucesso");
        } else {
            lc.setId(idEditando);
            Local alterado = dao.alterar(lc);
            if (alterado != null) {
                JOptionPane.showMessageDialog(rootPane, "Local alterado com sucesso");
            } else {
                JOptionPane.showMessageDialog(rootPane, "Não foi possível alterar o local");
            }
            idEditando = null;
            jButton1.setText("Gravar");
        }

        nomeField.setText("");
        enderecoField.setText("");
        nomeRespField.setText("");
        celularRespField.setText("");
        emailRespField.setText("");
        preencherTabela();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void buscarPorIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarPorIdActionPerformed
        String texto = jTextField1.getText().trim();

        if (texto.isEmpty()) {
            preencherTabela();
            return;
        }

        int id;
        try {
            id = Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(rootPane, "Digite um ID numérico válido.");
            return;
        }

        LocalDao dao = new LocalDao();
        Local l = dao.consultar(id);

        if (l == null) {
            preencherTabela();
            JOptionPane.showMessageDialog(rootPane, "Nenhum local com o id: " + id);
        } else {
            DefaultTableModel modelo = (DefaultTableModel) tabelaLocais.getModel();
            modelo.setRowCount(0);

            modelo.addRow(new Object[]{
                l.getId(),
                l.getNome(),
                l.getEndereco(),
                l.getNomeResponsavel(),
                l.getCelularResponsavel(),
                l.getEmailResponsavel()
            });
        }
    }//GEN-LAST:event_buscarPorIdActionPerformed

    private void deletarPorIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletarPorIdActionPerformed
        String texto = jTextField1.getText().trim();

        if (texto.isEmpty()) {
            preencherTabela();
            JOptionPane.showMessageDialog(rootPane, "Informe um ID para deletar");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(rootPane, "Digite um ID numérico válido.");
            return;
        }

        LocalDao dao = new LocalDao();
        int resposta = JOptionPane.showConfirmDialog(
                rootPane,
                "Deseja realmente deletar o local de id: " + id + "?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta == JOptionPane.YES_OPTION) {
            dao.deletar(id);
            preencherTabela();
            JOptionPane.showMessageDialog(rootPane, "Local deletado com sucesso!");
        }
    }//GEN-LAST:event_deletarPorIdActionPerformed

    private void alterarPorIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alterarPorIdActionPerformed
        String texto = jTextField1.getText().trim();

        if (texto.isEmpty()) {
            preencherTabela();
            return;
        }

        int id;
        try {
            id = Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(rootPane, "Digite um ID numérico válido.");
            return;
        }

        LocalDao dao = new LocalDao();
        Local l = dao.consultar(id);

        if (l == null) {
            JOptionPane.showMessageDialog(rootPane, "Nenhum local encontrado com o id: " + id);
            return;
        }

        idEditando = l.getId();
        nomeField.setText(l.getNome());
        enderecoField.setText(l.getEndereco());
        nomeRespField.setText(l.getNomeResponsavel());
        celularRespField.setText(l.getCelularResponsavel());
        emailRespField.setText(l.getEmailResponsavel());
        jButton1.setText("Salvar Alteração");
    }//GEN-LAST:event_alterarPorIdActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton alterarPorId;
    private javax.swing.JButton buscarPorId;
    private javax.swing.JFormattedTextField celularRespField;
    private javax.swing.JButton deletarPorId;
    private javax.swing.JTextField emailRespField;
    private javax.swing.JTextField enderecoField;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField nomeField;
    private javax.swing.JTextField nomeRespField;
    private javax.swing.JTable tabelaLocais;
    // End of variables declaration//GEN-END:variables
}
