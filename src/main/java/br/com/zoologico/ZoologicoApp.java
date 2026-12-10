package br.com.zoologico;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

/** Interface gráfica do sistema de gerenciamento do zoológico. */
public class ZoologicoApp extends JFrame {
    private final AnimalDAO dao=new AnimalDAO();
    private final JTextField nome=new JTextField(14), especie=new JTextField(14),
        peso=new JTextField(14), idade=new JTextField(14), habitat=new JTextField(14);
    private final JComboBox<String> sexo=new JComboBox<>(new String[]{"Macho","Fêmea","Não informado"});
    private final JComboBox<String> situacao=new JComboBox<>(new String[]{"Disponível","Em tratamento","Quarentena","Transferido"});
    private final DefaultTableModel modelo=new DefaultTableModel(
        new String[]{"ID","Nome","Espécie","Sexo","Peso (kg)","Idade","Habitat","Situação"},0) {
        @Override public boolean isCellEditable(int r,int c){return false;}
    };
    private final JTable tabela=new JTable(modelo);

    public ZoologicoApp() {
        super("Sistema de Gerenciamento de Zoológico");
        setDefaultCloseOperation(EXIT_ON_CLOSE); setSize(1050,600);
        setMinimumSize(new Dimension(850,500)); setLocationRelativeTo(null);
        montarTela(); atualizarTabela();
    }
    private void montarTela() {
        JPanel base=new JPanel(new BorderLayout(10,10));
        base.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JLabel titulo=new JLabel("GERENCIAMENTO DE ANIMAIS",SwingConstants.CENTER);
        titulo.setFont(new Font("Arial",Font.BOLD,22)); base.add(titulo,BorderLayout.NORTH);

        JPanel centro=new JPanel(new BorderLayout(10,10));
        centro.add(formulario(),BorderLayout.WEST);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setAutoCreateRowSorter(true); tabela.setRowHeight(24);
        tabela.getSelectionModel().addListSelectionListener(e->{if(!e.getValueIsAdjusting()) preencherFormulario();});
        centro.add(new JScrollPane(tabela),BorderLayout.CENTER);
        base.add(centro,BorderLayout.CENTER); base.add(botoes(),BorderLayout.SOUTH);
        setContentPane(base);
    }
    private JPanel formulario() {
        JPanel p=new JPanel(new GridBagLayout()); p.setBorder(BorderFactory.createTitledBorder("Dados do animal"));
        GridBagConstraints c=new GridBagConstraints(); c.insets=new Insets(5,5,5,5); c.fill=GridBagConstraints.HORIZONTAL;
        campo(p,c,"Nome:",nome); campo(p,c,"Espécie:",especie); campo(p,c,"Sexo:",sexo);
        campo(p,c,"Peso (kg):",peso); campo(p,c,"Idade (anos):",idade);
        campo(p,c,"Habitat:",habitat); campo(p,c,"Situação:",situacao);
        p.setPreferredSize(new Dimension(260,350)); return p;
    }
    private void campo(JPanel p,GridBagConstraints c,String texto,Component comp) {
        c.gridx=0; c.gridy++; p.add(new JLabel(texto),c); c.gridx=1; p.add(comp,c);
    }
    private JPanel botoes() {
        JPanel p=new JPanel(new FlowLayout(FlowLayout.CENTER,10,5));
        JButton cadastrar=new JButton("Cadastrar"), editar=new JButton("Editar"),
            excluir=new JButton("Excluir"), limpar=new JButton("Limpar"), atualizar=new JButton("Atualizar lista");
        cadastrar.addActionListener(e->cadastrar()); editar.addActionListener(e->editar());
        excluir.addActionListener(e->excluir()); limpar.addActionListener(e->limpar());
        atualizar.addActionListener(e->atualizarTabela());
        p.add(cadastrar);p.add(editar);p.add(excluir);p.add(limpar);p.add(atualizar);return p;
    }
    private Animal lerFormulario() {
        String n=nome.getText().trim(), es=especie.getText().trim(), pt=peso.getText().trim().replace(',','.'),
            it=idade.getText().trim(), h=habitat.getText().trim();
        if(n.isEmpty()||es.isEmpty()||pt.isEmpty()||it.isEmpty()||h.isEmpty())
            throw new IllegalArgumentException("Preencha todos os campos.");
        double p=Double.parseDouble(pt); int i=Integer.parseInt(it);
        if(p<=0||i<0) throw new IllegalArgumentException("O peso deve ser maior que zero e a idade não pode ser negativa.");
        return new Animal(n,es,(String)sexo.getSelectedItem(),p,i,h,(String)situacao.getSelectedItem());
    }
    private void cadastrar() {
        try {dao.cadastrar(lerFormulario()); atualizarTabela(); limpar(); mensagem("Animal cadastrado com sucesso!");}
        catch(NumberFormatException e){erro("Informe peso e idade usando números válidos.");}
        catch(IllegalArgumentException|SQLException e){erro(e.getMessage());}
    }
    private void editar() {
        int linha=tabela.getSelectedRow(); if(linha<0){erro("Selecione um animal para editar.");return;}
        try {
            int row=tabela.convertRowIndexToModel(linha), id=(int)modelo.getValueAt(row,0);
            Animal a=lerFormulario(); a.setId(id); dao.atualizar(a);
            atualizarTabela(); limpar(); mensagem("Cadastro atualizado!");
        } catch(NumberFormatException e){erro("Informe peso e idade usando números válidos.");}
          catch(IllegalArgumentException|SQLException e){erro(e.getMessage());}
    }
    private void excluir() {
        int linha=tabela.getSelectedRow(); if(linha<0){erro("Selecione um animal para excluir.");return;}
        if(JOptionPane.showConfirmDialog(this,"Deseja realmente excluir o animal selecionado?",
            "Confirmar exclusão",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
            try {
                int row=tabela.convertRowIndexToModel(linha), id=(int)modelo.getValueAt(row,0);
                dao.excluir(id); atualizarTabela(); limpar(); mensagem("Animal excluído!");
            } catch(SQLException e){erro("Não foi possível excluir: "+e.getMessage());}
        }
    }
    private void atualizarTabela() {
        modelo.setRowCount(0);
        try {
            List<Animal> animais=dao.listarTodos();
            for(Animal a:animais) modelo.addRow(new Object[]{a.getId(),a.getNome(),a.getEspecie(),
                a.getSexo(),a.getPeso(),a.getIdade(),a.getHabitat(),a.getDisponibilidade()});
        } catch(SQLException e){erro("Não foi possível carregar os animais: "+e.getMessage());}
    }
    private void preencherFormulario() {
        int linha=tabela.getSelectedRow(); if(linha<0)return;
        int r=tabela.convertRowIndexToModel(linha);
        nome.setText(String.valueOf(modelo.getValueAt(r,1))); especie.setText(String.valueOf(modelo.getValueAt(r,2)));
        sexo.setSelectedItem(modelo.getValueAt(r,3)); peso.setText(String.valueOf(modelo.getValueAt(r,4)));
        idade.setText(String.valueOf(modelo.getValueAt(r,5))); habitat.setText(String.valueOf(modelo.getValueAt(r,6)));
        situacao.setSelectedItem(modelo.getValueAt(r,7));
    }
    private void limpar() {
        nome.setText("");especie.setText("");sexo.setSelectedIndex(0);peso.setText("");
        idade.setText("");habitat.setText("");situacao.setSelectedIndex(0);
        tabela.clearSelection();nome.requestFocus();
    }
    private void mensagem(String s){JOptionPane.showMessageDialog(this,s,"Sistema do Zoológico",JOptionPane.INFORMATION_MESSAGE);}
    private void erro(String s){JOptionPane.showMessageDialog(this,s,"Atenção",JOptionPane.WARNING_MESSAGE);}
    public static void main(String[] args) {
        Database.criarTabela();
        SwingUtilities.invokeLater(()->new ZoologicoApp().setVisible(true));
    }
}