package Aggregation;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;

public class ClientManagement extends JFrame{
	JPanel clientTab, accountTab, statisticTab;
	ArrayList<Client> clientList = new ArrayList<Client>();
	ArrayList<Account> accountList = new ArrayList<Account>();
	int currentClient =-1;
	JTextArea txtArea;
	JTextField nameTxt;
	JTextField numberTxt;
	JTextField accountNoTxt,balanceTxt;
	JRadioButton savingRb, normalRb;
	JLabel lbTotalBalance;
	
	
	
	public ClientManagement() {
		super("Client Management");
		clientTab = new JPanel();
		accountTab = new JPanel();
		statisticTab = new JPanel();
		JTabbedPane tabs = new JTabbedPane();
		
		tabs.add(clientTab, "Client Information");
		tabs.add(accountTab, "Account Information");
		tabs.add(statisticTab, "Statistic");
		
		this.add(tabs); // add tabbedPane to the frame
		Client_GUI();
		Account_GUI();
		Statistic_GUI();
		
	}
	
	public void Client_GUI() {
		clientTab.setLayout(new BorderLayout());
		JLabel lb1, lb2;
		lb1 = new JLabel("Client Name: ");
		lb2 = new JLabel("Phone Number: ");
		
		nameTxt = new JTextField(20);
		numberTxt = new JTextField(20);
		
		JButton addBtn = new JButton("Add");

		JButton updateBtn = new JButton("Update");
		
		JButton nextBtn = new JButton("Next");
		
		JPanel addPn = new JPanel();
		JPanel btnPn = new JPanel();
		addPn.add(lb1);
		addPn.add(nameTxt);
		addPn.add(lb2);
		addPn.add(numberTxt);
		addPn.add(addBtn);
		addPn.add(updateBtn);
		btnPn.add(nextBtn);
		
		clientTab.add(addPn, BorderLayout.NORTH);
		clientTab.add(btnPn, BorderLayout.SOUTH);
		
		addBtn.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				Client client = new Client(nameTxt.getText(), numberTxt.getText());
				clientList.add(client);
				currentClient = currentClient +1;
				showDetailClient_Accounts();
				showStatistic();		
			}
			
		});
		
		nextBtn.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				if (currentClient >=0) { 
					if (currentClient == clientList.size()-1)
					
						currentClient = 0;
					else
						currentClient = currentClient +1;
					
					showDetailClient_Accounts();
					showStatistic();
				}
			
		}
		
		
	});
	}
	
	public void Account_GUI() {
		
		JPanel addPn = new JPanel();
		JPanel displayPn = new JPanel();
		
		JLabel lb1 = new JLabel("Account No:");
		accountNoTxt = new JTextField(15);
		JLabel lb2 = new JLabel("Balance:");
		balanceTxt = new JTextField(10);
		savingRb = new JRadioButton("Saving Account");
		normalRb = new JRadioButton("Normal Account");
		normalRb.setSelected(true); // set normal account as default
		ButtonGroup group = new ButtonGroup();
		group.add(normalRb);
		group.add(savingRb);
		JButton addBtn = new JButton("Add");
		txtArea = new JTextArea(10,40);
		
		addPn.add(lb1);
		addPn.add(accountNoTxt);
		addPn.add(lb2);
		addPn.add(balanceTxt);
		addPn.add(normalRb);
		addPn.add(savingRb);
		addPn.add(addBtn);
	
		
		addBtn.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				String accountNo = accountNoTxt.getText();
				if (accountNo.isEmpty() ==false) 
					try {
						Double balance = Double.parseDouble(balanceTxt.getText());
						Boolean saving = false;
						if (savingRb.isSelected())
							saving =true;
						Account account = new Account(accountNo, balance, saving);
						accountList.add(account);
						txtArea.append(account.toString() + "\n");
						if (currentClient != -1) {
							clientList.get(currentClient).addAccount(account);
							accountNoTxt.setText("");
							balanceTxt.setText("");
							
						}
						showStatistic();
						
					
					}catch(Exception exception) {
							System.out.println("Invalid input");
						}
			}
			
		});
		
		
		
		
		displayPn.add(new JScrollPane(txtArea));
		
		accountTab.setLayout(new BorderLayout());
		accountTab.add(addPn, BorderLayout.NORTH);
		accountTab.add(displayPn, BorderLayout.CENTER);
		
	}
	
	public void Statistic_GUI() {
	
			
			lbTotalBalance = new JLabel("Total balance of all account of the user " + " name" + " is " + "0");
			statisticTab.add(lbTotalBalance);
		
		
	}
	
	public void showDetailClient_Accounts() {
		if (currentClient !=-1) {
			
			nameTxt.setText(clientList.get(currentClient).getName());
			numberTxt.setText(String.valueOf(clientList.get(currentClient).getPhone()));
			
			//display in Account tab
			
			txtArea.setText("");
			txtArea.setText(clientList.get(currentClient).getAccountsString());
			accountNoTxt.setText("");
			balanceTxt.setText("");
			
			
			
		}
	
	}
	
	public void showStatistic() {
		if ((currentClient !=-1) && 	(!nameTxt.getText().isEmpty())) {
			double totalbalance = clientList.get(currentClient).getTotalBalance();
			lbTotalBalance.setText("Total balance of all account of the user " + nameTxt.getText()  + " is " + String.valueOf(totalbalance));
			
			
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClientManagement win = new ClientManagement();
		win.setVisible(true);
		win.pack();

	}

}
