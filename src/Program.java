import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class Program {

	public static void main(String[] args) {
		
		JFrame janela = new JFrame("Cadastro cidade");
		janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		janela.getContentPane().setLayout(new BorderLayout());
		
		DefaultTableModel dados = new DefaultTableModel();
		dados.addColumn("UF");
		dados.addColumn("Cidade");
		dados.addColumn("População");
		
		
		JTable tabela = new JTable(dados);
		
		tabela.setRowSelectionAllowed(true);
		tabela.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		
		
		JScrollPane scrolTabela = new JScrollPane(tabela);
		janela.add(scrolTabela, BorderLayout.CENTER);
		
		JPanel painel = new JPanel();
		
		String[] ufs = {"AC",
				 "AL",
				 "AP",
				 "AM",
				 "BA",
				 "CE",
				 "DF",
				 "ES",
				 "GO",
				 "MA",
				 "MT",
				 "MS",
				 "MG",
				 "PA",
				 "PB",
				 "PR",
				 "PE",
				 "PI",
				 "RJ",
				 "RN",
				 "RS",
				 "RO",
				 "RR",
				 "SC",
				 "SP",
				 "SE",
				 "TO" };
		
		JComboBox<String> jcbUF = new JComboBox<>(ufs);
		jcbUF.setSelectedIndex(0);
		painel.add(jcbUF);
		
		DefaultCellEditor editor = new DefaultCellEditor(jcbUF);
		
		tabela.getColumnModel().getColumn(0).setCellEditor(editor);
		
		
		janela.add(painel, BorderLayout.NORTH);
		
		JLabel lcidade = new JLabel("Cidade: ");
		painel.add(lcidade);
		
		JTextField txtCidade = new JTextField(20);
		painel.add(txtCidade);
		
		JLabel lpopulacao = new JLabel("População: ");
		painel.add(lpopulacao);
		
		JTextField txtpopulacao = new JTextField(20);
		painel.add(txtpopulacao);
		
		JButton btncadastrar = new JButton("Cadastrar");
		painel.add(btncadastrar);
		
		JButton btnexcluir = new JButton("Excluir");
		painel.add(btnexcluir);
		
		
		
		btncadastrar.addActionListener(
				new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						String uf = (String) jcbUF.getSelectedItem();
						String cidade = txtCidade.getText();
						String populacao = txtpopulacao.getText();
						
						dados.addRow(new Object[] {uf, cidade, populacao});
						txtCidade.setText("");
						txtpopulacao.setText("");
					}
				
			});
		
		btnexcluir.addActionListener(
				new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						int[] linhas = tabela.getSelectedRows();
						
						for (int i = linhas.length - 1; i >= 0; i--) {
							dados.removeRow(linhas[i]);
						}
						
						
					}
				}
				);
		
		 JMenuItem itemExcluir = new JMenuItem("Excluir linha");
	        itemExcluir.addActionListener(
	            new ActionListener() {
	                @Override
	                public void actionPerformed(ActionEvent evt) {

	                    int linha = tabela.getSelectedRow();
	               
	                    if (linha >= 0) {
	                        dados.removeRow(linha);
	                    }
	                }
	            }
	        );
	        
	        JMenuItem itemDuplicar = new JMenuItem("Duplicar linha");
	        itemDuplicar.addActionListener(new ActionListener() {
	                @Override
	                public void actionPerformed(ActionEvent evt) {

	                    int quantidadeColunas = dados.getColumnCount();

	                    Object[] temp = new Object[quantidadeColunas];

	                    int linha = tabela.getSelectedRow();

	                    if (linha >= 0) {
	                        for (int i = 0; i < quantidadeColunas; i++) {
	                            temp[i] = tabela.getValueAt(linha, i);
	                        }
	                        
	                        dados.insertRow(linha + 1, temp);
	                    }
	                }
	            }
	        );

	        JPopupMenu popupMenu = new JPopupMenu();
	        

	        popupMenu.add(itemDuplicar);
	        popupMenu.addSeparator();
	        popupMenu.add(itemExcluir);
	        
	        
	        tabela.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    mostrarPopup(e);
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    mostrarPopup(e);
                }

                private void mostrarPopup(MouseEvent e) {

                    if (e.isPopupTrigger()) {

                        int linha = tabela.rowAtPoint(e.getPoint());

                        if (linha >= 0) {
                            tabela.setRowSelectionInterval(linha, linha);

                            popupMenu.show(tabela, e.getX(), e.getY());
                        }
                    }
                }
            }
        );


			
		janela.pack();
		janela.setVisible(true);
	}

}
