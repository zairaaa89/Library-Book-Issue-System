//Package
package MyPkg;

//Imports
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import java.awt.Color;

public class LibraryFrame extends JFrame {

	// Custom Exceptions

	class EmptyFieldException extends Exception {
		public EmptyFieldException(String message) {
			super(message);
		}
	}

	class InvalidRollNumberException extends Exception {
		public InvalidRollNumberException(String message) {
			super(message);
		}
	}

	class InvalidDateException extends Exception {
		public InvalidDateException(String message) {
			super(message);
		}
	}

	class NullSelectionException extends Exception {
		public NullSelectionException(String message) {
			super(message);
		}
	}

	// COMPONENT DECLARATION
	private JPanel contentPane;

	private JTextField txtName;
	private JTextField txtRoll;
	private JTextField txtBook;
	private JTextField txtIssueDate;
	private JTextField txtReturnDate;

	private JTextArea txtRemarks;

	private JComboBox<String> comboCategory;

	private JRadioButton rbNew;
	private JRadioButton rbOld;

	private JButton btnIssue;
	private JButton btnReset;
	private JButton btnExit;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				LibraryFrame frame = new LibraryFrame();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public LibraryFrame() {

		setTitle("Library Book Issue System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 720, 550);

		contentPane = new JPanel();
		contentPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		contentPane.setBackground(new java.awt.Color(245, 248, 255));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		Font labelFont = new Font("Tahoma", Font.BOLD, 14);

		JLabel lblHeading = new JLabel("Library Book Issue System");
		lblHeading.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 24));
		lblHeading.setBounds(180, 20, 400, 40);
		contentPane.add(lblHeading);

		// Student Name
		JLabel lblName = new JLabel("Student Name");
		lblName.setFont(labelFont);
		lblName.setBounds(50, 90, 150, 25);
		contentPane.add(lblName);

		txtName = new JTextField();
		txtName.setBounds(200, 90, 200, 30);
		contentPane.add(txtName);

		// Roll Number
		JLabel lblRoll = new JLabel("Roll Number");
		lblRoll.setFont(labelFont);
		lblRoll.setBounds(420, 90, 120, 25);
		contentPane.add(lblRoll);

		txtRoll = new JTextField();
		txtRoll.setBounds(520, 90, 150, 30);
		contentPane.add(txtRoll);

		// Book Title
		JLabel lblBook = new JLabel("Book Title");
		lblBook.setFont(labelFont);
		lblBook.setBounds(50, 140, 120, 25);
		contentPane.add(lblBook);

		txtBook = new JTextField();
		txtBook.setBounds(200, 140, 200, 30);
		contentPane.add(txtBook);

		// Category
		JLabel lblCategory = new JLabel("Category");
		lblCategory.setFont(labelFont);
		lblCategory.setBounds(420, 140, 120, 25);
		contentPane.add(lblCategory);

		String categories[] = {
				"Programming",
				"AI",
				"Databases",
				"Networking",
				"Cyber Security"
		};

		comboCategory = new JComboBox<>(categories);
		comboCategory.setBounds(520, 140, 150, 30);
		contentPane.add(comboCategory);

		// Book Type
		JLabel lblType = new JLabel("Book Type");
		lblType.setFont(labelFont);
		lblType.setBounds(50, 200, 120, 25);
		contentPane.add(lblType);

		rbNew = new JRadioButton("New Edition");
		rbNew.setBounds(200, 200, 120, 25);
		contentPane.add(rbNew);

		rbOld = new JRadioButton("Old Edition");
		rbOld.setBounds(330, 200, 120, 25);
		contentPane.add(rbOld);

		ButtonGroup bg = new ButtonGroup();
		bg.add(rbNew);
		bg.add(rbOld);
		comboCategory.setSelectedItem(null);
		bg.clearSelection();

		// Issue Date
		JLabel lblIssue = new JLabel("Issue Date");
		lblIssue.setFont(labelFont);
		lblIssue.setBounds(50, 250, 120, 25);
		contentPane.add(lblIssue);

		txtIssueDate = new JTextField();
		txtIssueDate.setBounds(200, 250, 200, 30);
		contentPane.add(txtIssueDate);

		// Return Date
		JLabel lblReturn = new JLabel("Return Date");
		lblReturn.setFont(labelFont);
		lblReturn.setBounds(50, 300, 120, 25);
		contentPane.add(lblReturn);

		txtReturnDate = new JTextField();
		txtReturnDate.setBounds(200, 300, 200, 30);
		contentPane.add(txtReturnDate);

		// Remarks
		JLabel lblRemarks = new JLabel("Remarks");
		lblRemarks.setFont(labelFont);
		lblRemarks.setBounds(50, 360, 120, 25);
		contentPane.add(lblRemarks);

		txtRemarks = new JTextArea();
		txtRemarks.setBounds(200, 350, 250, 70);
		contentPane.add(txtRemarks);

		// Buttons
		btnIssue = new JButton("Issue Book");
		btnIssue.setBounds(90, 450, 140, 35);
		contentPane.add(btnIssue);

		btnReset = new JButton("Reset");
		btnReset.setBounds(260, 450, 120, 35);
		contentPane.add(btnReset);

		btnExit = new JButton("Exit");
		btnExit.setBounds(420, 450, 120, 35);
		contentPane.add(btnExit);

		// ISSUE BUTTON
		btnIssue.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {

					String name = txtName.getText().trim();
					String roll = txtRoll.getText().trim();
					String book = txtBook.getText().trim();
					String issue = txtIssueDate.getText().trim();
					String ret = txtReturnDate.getText().trim();
					String remarks = txtRemarks.getText().trim();

					// Empty checks (field-wise)
					if (name.equals("")) throw new EmptyFieldException("Student Name cannot be empty!");
					if (roll.equals("")) throw new EmptyFieldException("Roll Number cannot be empty!");
					if (book.equals("")) throw new EmptyFieldException("Book Title cannot be empty!");
					if (issue.equals("")) throw new EmptyFieldException("Issue Date cannot be empty!");
					if (ret.equals("")) throw new EmptyFieldException("Return Date cannot be empty!");
					if (remarks.equals("")) throw new EmptyFieldException("Remarks cannot be empty!");

					// Roll number validation
					for (int i = 0; i < roll.length(); i++) {
						char ch = roll.charAt(i);
						if (ch < '0' || ch > '9') {
							throw new InvalidRollNumberException("Invalid Roll Number: only digits are allowed!");
						}
					}

					int rollNumber = Integer.parseInt(roll);

					// Category check
					if (comboCategory.getSelectedItem() == null) {
						throw new NullSelectionException("Please select a book category!");
					}

					String category = comboCategory.getSelectedItem().toString();

					// Book type check
					String type = "";

					if (rbNew.isSelected()) {
						type = "New Edition";
					} else if (rbOld.isSelected()) {
						type = "Old Edition";
					} else {
						throw new NullSelectionException("Please select a book type!");
					}

					// Date validation
					int issueDate = Integer.parseInt(issue);
					int returnDate = Integer.parseInt(ret);

					if (returnDate < issueDate) {
						throw new InvalidDateException("Return date must be same or after issue date!");
					}

					JOptionPane.showMessageDialog(null,
							"Book Issued Successfully!\n\n"
									+ "Student Name: " + name
									+ "\nRoll Number: " + rollNumber
									+ "\nBook Title: " + book
									+ "\nCategory: " + category
									+ "\nBook Type: " + type
									+ "\nIssue Date: " + issue
									+ "\nReturn Date: " + ret
									+ "\nRemarks: " + remarks);

				}

				catch (EmptyFieldException ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage());
				}

				catch (InvalidRollNumberException ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage());
				}

				catch (InvalidDateException ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage());
				}

				catch (NullSelectionException ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage());
				}

				catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null,
							"Issue Date and Return Date must be numeric values!");
				}

				catch (Exception ex) {
					JOptionPane.showMessageDialog(null,
							"Unexpected Error Occurred!");
				}

				finally {
					JOptionPane.showMessageDialog(null,
							"Operation Completed");
				}
			}
		});

		// RESET
		btnReset.addActionListener(e -> {
			txtName.setText("");
			txtRoll.setText("");
			txtBook.setText("");
			txtIssueDate.setText("");
			txtReturnDate.setText("");
			txtRemarks.setText("");
			comboCategory.setSelectedIndex(0);
			rbNew.setSelected(false);
			rbOld.setSelected(false);
		});

		// EXIT
		btnExit.addActionListener(e -> System.exit(0));
	}
}