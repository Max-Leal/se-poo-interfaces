package formularios;

import DAO.CompromissoDao;
import DAO.ContatoDao;
import DAO.LocalDao;
import entidades.Compromisso;
import entidades.Contato;
import entidades.Local;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Compromissos extends javax.swing.JFrame {

    private Integer idEditando = null;

    public Compromissos() {
        initComponents();
        configurarMascaras();
        carregarCombos();
        preencherTabela();
    }

    private void configurarMascaras() {
        try {
            javax.swing.text.MaskFormatter maskData = new javax.swing.text.MaskFormatter("##/##/####");
            maskData.setPlaceholderCharacter('_');
            dataField.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(maskData));

            javax.swing.text.MaskFormatter maskHora = new javax.swing.text.MaskFormatter("##:##");
            maskHora.setPlaceholderCharacter('_');
            horaField.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(maskHora));
        } catch (java.text.ParseException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void carregarCombos() {
        contatoCombo.removeAllItems();
        ContatoDao contatoDao = new ContatoDao();
        for (Contato c : contatoDao.consultar()) {
            contatoCombo.addItem(c);
        }

        localCombo.removeAllItems();
        LocalDao localDao = new LocalDao();
        for (Local l : localDao.consultar()) {
            localCombo.addItem(l);
        }
    }

    public void preencherTabela() {
        DefaultTableModel modelo = (DefaultTableModel) tabelaCompromissos.getModel();
        modelo.setRowCount(0);

        CompromissoDao dao = new CompromissoDao();
        List<Compromisso> lista = dao.consultar();
        for (Compromisso cp : lista) {
            modelo.addRow(new Object[]{
                cp.getId(),
                cp.getContato().getNome(),
                cp.getLocal().getNome(),
                cp.getData(),
                cp.getHora(),
                cp.getObservacao()
            });
        }
    }

    private void selecionarContatoPorId(int idContato) {
        for (int i = 0; i < contatoCombo.getItemCount(); i++) {
            Contato c = contatoCombo.getItemAt(i);
            if (c.getId() == idContato) {
                contatoCombo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void selecionarLocalPorId(int idLocal) {
        for (int i = 0; i < localCombo.getItemCount(); i++) {
            Local l = localCombo.getItemAt(i);
            if (l.getId() == idLocal) {
                localCombo.setSelectedIndex(i);
                return;
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        contatoCombo = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        localCombo = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        dataField = new javax.swing.JFormattedTextField();
        jLabel7 = new javax.swing.JLabel();
        horaField = new javax.swing.JFormattedTextField();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        observacaoArea = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        buscarPorId = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelaCompromissos = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        deletarPorId = new javax.swing.JButton();
        alterarPorId = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de Compromissos");

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("Contato:");
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("Local:");
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("Data:");
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("Hora:");
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setText("Observação:");

        dataField.setToolTipText("Ex: 25/11/2026");
        horaField.setToolTipText("Ex: 19:30");

        observacaoArea.setColumns(20);
        observacaoArea.setLineWrap(true);
        observacaoArea.setRows(3);
        observacaoArea.setWrapStyleWord(true);
        jScrollPane1.setViewportView(observacaoArea);

        jButton1.setText("Gravar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Cadastro de Compromisso");

        jPanel1.setBackground(new java.awt.Color(220, 220, 220));

        jTextField1.setToolTipText("Buscar por ID");

        buscarPorId.setText("Buscar");
        buscarPorId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarPorIdActionPerformed(evt);
            }
        });

        tabelaCompromissos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "id", "contato", "local", "data", "hora", "observação"
            }
        ));
        jScrollPane2.setViewportView(tabelaCompromissos);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Buscar compromisso");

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
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)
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
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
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
                            .addComponent(contatoCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(localCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dataField, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(horaField, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                            .addComponent(contatoCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(localCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(dataField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(horaField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jButton1)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Contato contatoSelecionado = (Contato) contatoCombo.getSelectedItem();
        Local localSelecionado = (Local) localCombo.getSelectedItem();

        if (contatoSelecionado == null) {
            JOptionPane.showMessageDialog(rootPane, "Cadastre e selecione um contato antes de gravar.");
            return;
        }
        if (localSelecionado == null) {
            JOptionPane.showMessageDialog(rootPane, "Cadastre e selecione um local antes de gravar.");
            return;
        }
        if (dataField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "A data deve ser informada.");
            return;
        }
        if (horaField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "A hora deve ser informada.");
            return;
        }

        Compromisso cp = new Compromisso();
        cp.setContato(contatoSelecionado);
        cp.setLocal(localSelecionado);
        cp.setData(dataField.getText().trim());
        cp.setHora(horaField.getText().trim());
        cp.setObservacao(observacaoArea.getText().trim());

        CompromissoDao dao = new CompromissoDao();

        if (idEditando == null) {
            dao.inserir(cp);
            JOptionPane.showMessageDialog(rootPane, "Compromisso cadastrado com sucesso!");
        } else {
            cp.setId(idEditando);
            Compromisso alterado = dao.alterar(cp);
            if (alterado != null) {
                JOptionPane.showMessageDialog(rootPane, "Compromisso alterado com sucesso!");
            } else {
                JOptionPane.showMessageDialog(rootPane, "Não foi possível alterar o compromisso.");
            }
            idEditando = null;
            jButton1.setText("Gravar");
        }

        dataField.setText("");
        horaField.setText("");
        observacaoArea.setText("");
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

        CompromissoDao dao = new CompromissoDao();
        Compromisso cp = dao.consultar(id);

        if (cp == null) {
            preencherTabela();
            JOptionPane.showMessageDialog(rootPane, "Nenhum compromisso com o id: " + id);
        } else {
            DefaultTableModel modelo = (DefaultTableModel) tabelaCompromissos.getModel();
            modelo.setRowCount(0);

            modelo.addRow(new Object[]{
                cp.getId(),
                cp.getContato().getNome(),
                cp.getLocal().getNome(),
                cp.getData(),
                cp.getHora(),
                cp.getObservacao()
            });
        }
    }//GEN-LAST:event_buscarPorIdActionPerformed

    private void deletarPorIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletarPorIdActionPerformed
        String texto = jTextField1.getText().trim();

        if (texto.isEmpty()) {
            preencherTabela();
            JOptionPane.showMessageDialog(rootPane, "Informe um ID para deletar.");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(rootPane, "Digite um ID numérico válido.");
            return;
        }

        CompromissoDao dao = new CompromissoDao();
        int resposta = JOptionPane.showConfirmDialog(
                rootPane,
                "Deseja realmente deletar o compromisso de id: " + id + "?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta == JOptionPane.YES_OPTION) {
            dao.deletar(id);
            preencherTabela();
            JOptionPane.showMessageDialog(rootPane, "Compromisso deletado com sucesso!");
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

        CompromissoDao dao = new CompromissoDao();
        Compromisso cp = dao.consultar(id);

        if (cp == null) {
            JOptionPane.showMessageDialog(rootPane, "Nenhum compromisso encontrado com o id: " + id);
            return;
        }

        idEditando = cp.getId();
        selecionarContatoPorId(cp.getContato().getId());
        selecionarLocalPorId(cp.getLocal().getId());
        dataField.setText(cp.getData());
        horaField.setText(cp.getHora());
        observacaoArea.setText(cp.getObservacao());
        jButton1.setText("Salvar Alteração");
    }//GEN-LAST:event_alterarPorIdActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton alterarPorId;
    private javax.swing.JButton buscarPorId;
    private javax.swing.JComboBox<Contato> contatoCombo;
    private javax.swing.JFormattedTextField dataField;
    private javax.swing.JButton deletarPorId;
    private javax.swing.JFormattedTextField horaField;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JComboBox<Local> localCombo;
    private javax.swing.JTextArea observacaoArea;
    private javax.swing.JTable tabelaCompromissos;
    // End of variables declaration//GEN-END:variables
}
