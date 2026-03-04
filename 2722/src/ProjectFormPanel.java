import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjectFormPanel extends JPanel {

    private JTextField tfProjectName;
    private JTextField tfTeamLeader;
    private JComboBox<String> cbTeamSize;
    private JComboBox<String> cbProjectType;
    private JTextField tfStartDate;

    private JButton btnSave;
    private JButton btnClear;

    public ProjectFormPanel() {
        init_components();
        build_layout();
        bind_events();
    }

    private void init_components() {
        tfProjectName = new JTextField(20);
        tfTeamLeader  = new JTextField(20);
        tfStartDate   = new JTextField(20);

        cbTeamSize = new JComboBox<>(new String[] { "Select...", "1–3", "4–6", "7–10", "10+" });
        cbProjectType = new JComboBox<>(new String[] { "Select...", "Web", "Mobile", "Desktop", "API" });

        btnSave = new JButton("Save");
        btnClear = new JButton("Clear");
    }

    private void build_layout() {
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 10, 8, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        // Project Name
        c.gridx = 0; c.gridy = row; c.weightx = 0;
        add(new JLabel("Project Name:"), c);
        c.gridx = 1; c.gridy = row; c.weightx = 1;
        add(tfProjectName, c);
        row++;

        // Team Leader
        c.gridx = 0; c.gridy = row; c.weightx = 0;
        add(new JLabel("Team Leader:"), c);
        c.gridx = 1; c.gridy = row; c.weightx = 1;
        add(tfTeamLeader, c);
        row++;

        // Team Size
        c.gridx = 0; c.gridy = row; c.weightx = 0;
        add(new JLabel("Team Size:"), c);
        c.gridx = 1; c.gridy = row; c.weightx = 1;
        add(cbTeamSize, c);
        row++;

        // Project Type
        c.gridx = 0; c.gridy = row; c.weightx = 0;
        add(new JLabel("Project Type:"), c);
        c.gridx = 1; c.gridy = row; c.weightx = 1;
        add(cbProjectType, c);
        row++;

        // Start Date
        c.gridx = 0; c.gridy = row; c.weightx = 0;
        add(new JLabel("Start Date (DD/MM/YYYY):"), c);
        c.gridx = 1; c.gridy = row; c.weightx = 1;
        add(tfStartDate, c);
        row++;

        // Buttons row
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(btnSave);
        buttonPanel.add(btnClear);

        c.gridx = 0; c.gridy = row; c.gridwidth = 2; c.weightx = 1;
        add(buttonPanel, c);
    }

    private void bind_events() {
        btnSave.addActionListener(e -> on_save());
        btnClear.addActionListener(e -> on_clear());
    }

    private void on_save() {
        String projectName = tfProjectName.getText().trim();
        String teamLeader  = tfTeamLeader.getText().trim();
        String startDate   = tfStartDate.getText().trim();

        int teamSizeIndex = cbTeamSize.getSelectedIndex();
        int projectTypeIndex = cbProjectType.getSelectedIndex();

        // Validation: boş text field olmasın + combobox valid seçilsin
        if (projectName.isEmpty() || teamLeader.isEmpty() || startDate.isEmpty()
                || teamSizeIndex == 0 || projectTypeIndex == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields and make valid selections.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return; // dosyaya yazma
        }

        String teamSize = (String) cbTeamSize.getSelectedItem();
        String projectType = (String) cbProjectType.getSelectedItem();

        // Record Time: kaydetme anı (modern Date/Time API)
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String recordTime = LocalDateTime.now().format(fmt);

        // Dosyaya append modunda yaz
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("projects.txt", true))) {
            bw.write("=== Project Entry ===");
            bw.newLine();
            bw.write("Project Name : " + projectName);
            bw.newLine();
            bw.write("Team Leader : " + teamLeader);
            bw.newLine();
            bw.write("Team Size : " + teamSize);
            bw.newLine();
            bw.write("Project Type : " + projectType);
            bw.newLine();
            bw.write("Start Date : " + startDate);
            bw.newLine();
            bw.write("Record Time : " + recordTime);
            bw.newLine();
            bw.write("====================");
            bw.newLine();
            bw.newLine();

            JOptionPane.showMessageDialog(
                    this,
                    "Project saved successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "File write error: " + ex.getMessage(),
                    "I/O Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void on_clear() {
        tfProjectName.setText("");
        tfTeamLeader.setText("");
        tfStartDate.setText("");

        cbTeamSize.setSelectedIndex(0);
        cbProjectType.setSelectedIndex(0);
    }
}