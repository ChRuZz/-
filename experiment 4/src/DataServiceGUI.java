import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Map;

public class DataServiceGUI {
    private DataServiceTXT dataService;
    private JFrame frame;
    private JTable dataTable;
    private DefaultTableModel tableModel;
    private JTextField keyField;
    private JTextField valueField;

    public DataServiceGUI() {
        dataService = new DataServiceTXT();
        initializeGUI();
        refreshTable();
    }

    private void initializeGUI() {
        // 创建主窗口
        frame = new JFrame("数据存储管理");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLayout(new BorderLayout(10, 10));

        // 创建顶部面板（添加数据）
        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 键输入
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("user:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        keyField = new JTextField(15);
        inputPanel.add(keyField, gbc);

        // 值输入
        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(new JLabel("password:"), gbc);

        gbc.gridx = 1;
        valueField = new JTextField(15);
        inputPanel.add(valueField, gbc);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

        JButton addButton = new JButton("添加/更新");
        addButton.addActionListener(this::addOrUpdateData);

        JButton deleteButton = new JButton("删除选中");
        deleteButton.addActionListener(this::deleteSelectedData);

        JButton refreshButton = new JButton("刷新");
        refreshButton.addActionListener(e -> refreshTable());

        JButton searchButton = new JButton("搜索");
        searchButton.addActionListener(this::searchData);

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(searchButton);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        inputPanel.add(buttonPanel, gbc);

        frame.add(inputPanel, BorderLayout.NORTH);

        // 创建表格显示数据
        String[] columnNames = {"user", "password"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // 表格不可编辑
            }
        };

        dataTable = new JTable(tableModel);
        dataTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        dataTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(dataTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("存储的数据"));

        frame.add(scrollPane, BorderLayout.CENTER);

        // 底部状态栏
        JPanel statusPanel = new JPanel(new BorderLayout());
        JLabel statusLabel = new JLabel("就绪");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        statusPanel.add(statusLabel, BorderLayout.WEST);

        JLabel countLabel = new JLabel("记录数: 0");
        countLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        statusPanel.add(countLabel, BorderLayout.EAST);

        frame.add(statusPanel, BorderLayout.SOUTH);

        // 显示窗口
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void addOrUpdateData(ActionEvent e) {
        String key = keyField.getText().trim();
        String value = valueField.getText().trim();

        if (key.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "键不能为空！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            dataService.put(key, value);
            keyField.setText("");
            valueField.setText("");
            refreshTable();
            JOptionPane.showMessageDialog(frame, "数据保存成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "保存失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedData(ActionEvent e) {
        int selectedRow = dataTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(frame, "请先选择要删除的行！", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String key = (String) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(
                frame,
                "确定要删除键为 '" + key + "' 的数据吗？",
                "确认删除",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                // 更新HashMap并写入文件
                dataService.put(key, null); // 可以改为remove方法，但根据现有接口，我们用null值标记删除
                // 实际上更好的做法是在DataServiceTXT中添加remove方法
                // 这里暂时用空值代替删除
                refreshTable();
                JOptionPane.showMessageDialog(frame, "删除成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "删除失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void searchData(ActionEvent e) {
        String searchTerm = JOptionPane.showInputDialog(frame, "请输入要搜索的键或值:", "搜索", JOptionPane.QUESTION_MESSAGE);

        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return;
        }

        searchTerm = searchTerm.trim().toLowerCase();
        tableModel.setRowCount(0);

        for (Map.Entry<String, String> entry : dataService.dataMap.entrySet()) {
            if (entry.getKey().toLowerCase().contains(searchTerm) ||
                    entry.getValue().toLowerCase().contains(searchTerm)) {
                tableModel.addRow(new Object[]{entry.getKey(), entry.getValue()});
            }
        }

        updateStatusBar();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);

        for (Map.Entry<String, String> entry : dataService.dataMap.entrySet()) {
            tableModel.addRow(new Object[]{entry.getKey(), entry.getValue()});
        }

        updateStatusBar();
    }

    private void updateStatusBar() {
        Container contentPane = frame.getContentPane();
        Component[] components = contentPane.getComponents();

        for (Component comp : components) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                if (panel.getLayout() instanceof BorderLayout) {
                    Component southComp = ((BorderLayout) panel.getLayout()).getLayoutComponent(BorderLayout.SOUTH);
                    if (southComp instanceof JPanel) {
                        JPanel statusPanel = (JPanel) southComp;
                        Component[] statusComponents = statusPanel.getComponents();
                        for (Component statusComp : statusComponents) {
                            if (statusComp instanceof JLabel) {
                                JLabel label = (JLabel) statusComp;
                                if (label.getText().startsWith("记录数:")) {
                                    label.setText("记录数: " + tableModel.getRowCount());
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        // 使用SwingUtilities确保线程安全
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new DataServiceGUI();
        });
    }
}