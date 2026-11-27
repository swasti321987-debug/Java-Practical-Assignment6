
package com.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class EmployeeForm extends JFrame {

    private EmployeeDAO dao = new EmployeeDAO();

    private JTextField idField = new JTextField(18);
    private JTextField nameField = new JTextField(18);
    private JTextField departmentField = new JTextField(18);
    private JTextField salaryField = new JTextField(18);

    private DefaultTableModel model;

    public EmployeeForm() {

        setTitle("Employee Management System");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
            "Employee Management System",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));

        form.setBorder(
            BorderFactory.createTitledBorder("Add New Employee")
        );

        form.add(new JLabel("Employee ID:"));
        form.add(idField);

        form.add(new JLabel("Name:"));
        form.add(nameField);

        form.add(new JLabel("Department:"));
        form.add(departmentField);

        form.add(new JLabel("Salary:"));
        form.add(salaryField);

        JButton submitButton = new JButton("Submit");

        JButton viewButton =
            new JButton("View All Employees");

        submitButton.addActionListener(e -> saveEmployee());

        viewButton.addActionListener(e -> loadEmployees());

        JPanel buttons = new JPanel();

        buttons.add(submitButton);
        buttons.add(viewButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(form, BorderLayout.CENTER);
        topPanel.add(buttons, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.CENTER);

        model = new DefaultTableModel(
            new String[]{
                "Employee ID",
                "Name",
                "Department",
                "Salary"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Employee Records")
        );

        add(scrollPane, BorderLayout.SOUTH);

        setVisible(true);
    }

    // Save employee
    private void saveEmployee() {

        try {

            int id = Integer.parseInt(idField.getText().trim());

            String name = nameField.getText().trim();

            String department =
                departmentField.getText().trim();

            BigDecimal salary =
                new BigDecimal(salaryField.getText().trim());

            if (id <= 0 || name.isEmpty()
                    || department.isEmpty()
                    || salary.signum() < 0) {

                JOptionPane.showMessageDialog(
                    this, "Please enter valid employee details."
                );

                return;
            }

            dao.addEmployee(id, name, department, salary);

            JOptionPane.showMessageDialog(
                this, "Employee added successfully!"
            );

            clearFields();

            loadEmployees();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Enter a valid Employee ID and Salary."
            );

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                this, "Database Error: " + ex.getMessage()
            );
        }
    }

    // Display all employees
    private void loadEmployees() {

        try {

            List<Object[]> employees = dao.getAllEmployees();

            model.setRowCount(0);

            for (Object[] employee : employees) {
                model.addRow(employee);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                this, "Database Error: " + ex.getMessage()
            );
        }
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        departmentField.setText("");
        salaryField.setText("");

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
            () -> new EmployeeForm()
        );
    }
}
