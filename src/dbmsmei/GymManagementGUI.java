package dbmsmei;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class GymManagementGUI {

    static final String DB_URL = "jdbc:mysql://localhost:3306/gym_management?useSSL=false&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASS = "dbms";

    JFrame frame;

    public GymManagementGUI() {
        frame = new JFrame("Gym Management System");
        frame.setSize(1000, 500);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Trainer", trainerPanel());
        tabs.add("Membership", membershipPanel());
        tabs.add("Member", memberPanel());

        frame.add(tabs);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    // ================= TRAINER =================
    JPanel trainerPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Name", "Contact", "Specialization"}, 0);
        JTable table = new JTable(model);

        JPanel btn = new JPanel();
        JButton load = new JButton("Load");
        JButton add = new JButton("Add");
        JButton delete = new JButton("Delete");
        JButton update = new JButton("Update");

        btn.add(load); btn.add(add); btn.add(delete); btn.add(update);

        // LOAD
        load.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection c = getConnection();
                 Statement s = c.createStatement()) {

                ResultSet rs = s.executeQuery("SELECT * FROM trainer");
                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getInt("trainer_id"),
                            rs.getString("name"),
                            rs.getString("contact"),
                            rs.getString("specialization")
                    });
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        // ADD
        add.addActionListener(e -> {
            try (Connection c = getConnection()) {

                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO trainer VALUES (?, ?, ?, ?)");

                ps.setInt(1, Integer.parseInt(JOptionPane.showInputDialog("ID")));
                ps.setString(2, JOptionPane.showInputDialog("Name"));
                ps.setString(3, JOptionPane.showInputDialog("Contact"));
                ps.setString(4, JOptionPane.showInputDialog("Specialization"));

                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Added!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        // DELETE
        delete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;

            int id = (int) model.getValueAt(row, 0);

            try (Connection c = getConnection()) {
                PreparedStatement ps = c.prepareStatement("DELETE FROM trainer WHERE trainer_id=?");
                ps.setInt(1, id);
                ps.executeUpdate();
                model.removeRow(row);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        // UPDATE
        update.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;

            try (Connection c = getConnection()) {

                int id = (int) model.getValueAt(row, 0);

                String name = JOptionPane.showInputDialog("Name", model.getValueAt(row, 1));
                String contact = JOptionPane.showInputDialog("Contact", model.getValueAt(row, 2));
                String spec = JOptionPane.showInputDialog("Specialization", model.getValueAt(row, 3));

                PreparedStatement ps = c.prepareStatement(
                        "UPDATE trainer SET name=?, contact=?, specialization=? WHERE trainer_id=?");

                ps.setString(1, name);
                ps.setString(2, contact);
                ps.setString(3, spec);
                ps.setInt(4, id);

                ps.executeUpdate();

                model.setValueAt(name, row, 1);
                model.setValueAt(contact, row, 2);
                model.setValueAt(spec, row, 3);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btn, BorderLayout.SOUTH);
        return panel;
    }

    // ================= MEMBERSHIP =================
    JPanel membershipPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Plan", "Duration", "Price"}, 0);
        JTable table = new JTable(model);

        JPanel btn = new JPanel();
        JButton load = new JButton("Load");
        JButton add = new JButton("Add");
        JButton delete = new JButton("Delete");
        JButton update = new JButton("Update");

        btn.add(load); btn.add(add); btn.add(delete); btn.add(update);

        load.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection c = getConnection();
                 Statement s = c.createStatement()) {

                ResultSet rs = s.executeQuery("SELECT * FROM membership");
                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getInt("membership_id"),
                            rs.getString("plan_name"),
                            rs.getInt("duration"),
                            rs.getDouble("price")
                    });
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        add.addActionListener(e -> {
            try (Connection c = getConnection()) {

                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO membership VALUES (?, ?, ?, ?)");

                ps.setInt(1, Integer.parseInt(JOptionPane.showInputDialog("ID")));
                ps.setString(2, JOptionPane.showInputDialog("Plan"));
                ps.setInt(3, Integer.parseInt(JOptionPane.showInputDialog("Duration")));
                ps.setDouble(4, Double.parseDouble(JOptionPane.showInputDialog("Price")));

                ps.executeUpdate();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        delete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;

            int id = (int) model.getValueAt(row, 0);

            try (Connection c = getConnection()) {
                PreparedStatement ps = c.prepareStatement("DELETE FROM membership WHERE membership_id=?");
                ps.setInt(1, id);
                ps.executeUpdate();
                model.removeRow(row);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        update.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;

            try (Connection c = getConnection()) {

                int id = (int) model.getValueAt(row, 0);

                String plan = JOptionPane.showInputDialog("Plan", model.getValueAt(row, 1));
                int duration = Integer.parseInt(JOptionPane.showInputDialog("Duration", model.getValueAt(row, 2)));
                double price = Double.parseDouble(JOptionPane.showInputDialog("Price", model.getValueAt(row, 3)));

                PreparedStatement ps = c.prepareStatement(
                        "UPDATE membership SET plan_name=?, duration=?, price=? WHERE membership_id=?");

                ps.setString(1, plan);
                ps.setInt(2, duration);
                ps.setDouble(3, price);
                ps.setInt(4, id);

                ps.executeUpdate();

                model.setValueAt(plan, row, 1);
                model.setValueAt(duration, row, 2);
                model.setValueAt(price, row, 3);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btn, BorderLayout.SOUTH);
        return panel;
    }

    // ================= MEMBER =================
    JPanel memberPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Name", "Contact", "Email", "Trainer ID", "Membership ID"}, 0);
        JTable table = new JTable(model);

        JPanel btn = new JPanel();
        JButton load = new JButton("Load");
        JButton add = new JButton("Add");
        JButton delete = new JButton("Delete");
        JButton update = new JButton("Update");

        btn.add(load); btn.add(add); btn.add(delete); btn.add(update);

        load.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection c = getConnection();
                 Statement s = c.createStatement()) {

                ResultSet rs = s.executeQuery("SELECT * FROM member");
                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getInt("member_id"),
                            rs.getString("name"),
                            rs.getString("contact"),
                            rs.getString("email"),
                            rs.getInt("trainer_id"),
                            rs.getInt("membership_id")
                    });
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        add.addActionListener(e -> {
            try (Connection c = getConnection()) {

                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO member VALUES (?, ?, ?, ?, ?, ?)");

                ps.setInt(1, Integer.parseInt(JOptionPane.showInputDialog("ID")));
                ps.setString(2, JOptionPane.showInputDialog("Name"));
                ps.setString(3, JOptionPane.showInputDialog("Contact"));
                ps.setString(4, JOptionPane.showInputDialog("Email"));
                ps.setInt(5, Integer.parseInt(JOptionPane.showInputDialog("Trainer ID")));
                ps.setInt(6, Integer.parseInt(JOptionPane.showInputDialog("Membership ID")));

                ps.executeUpdate();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        delete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;

            int id = (int) model.getValueAt(row, 0);

            try (Connection c = getConnection()) {
                PreparedStatement ps = c.prepareStatement("DELETE FROM member WHERE member_id=?");
                ps.setInt(1, id);
                ps.executeUpdate();
                model.removeRow(row);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        update.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;

            try (Connection c = getConnection()) {

                int id = (int) model.getValueAt(row, 0);

                String name = JOptionPane.showInputDialog("Name", model.getValueAt(row, 1));
                String contact = JOptionPane.showInputDialog("Contact", model.getValueAt(row, 2));
                String email = JOptionPane.showInputDialog("Email", model.getValueAt(row, 3));
                int tid = Integer.parseInt(JOptionPane.showInputDialog("Trainer ID", model.getValueAt(row, 4)));
                int mid = Integer.parseInt(JOptionPane.showInputDialog("Membership ID", model.getValueAt(row, 5)));

                PreparedStatement ps = c.prepareStatement(
                        "UPDATE member SET name=?, contact=?, email=?, trainer_id=?, membership_id=? WHERE member_id=?");

                ps.setString(1, name);
                ps.setString(2, contact);
                ps.setString(3, email);
                ps.setInt(4, tid);
                ps.setInt(5, mid);
                ps.setInt(6, id);

                ps.executeUpdate();

                model.setValueAt(name, row, 1);
                model.setValueAt(contact, row, 2);
                model.setValueAt(email, row, 3);
                model.setValueAt(tid, row, 4);
                model.setValueAt(mid, row, 5);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btn, BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GymManagementGUI::new);
    }
}