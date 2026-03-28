package view;

import controller.*;
import model.User;
import util.Constants;
import util.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

/**
 * Dashboard Frame
 * Main application window with sidebar navigation and main content area
 */
public class DashboardFrame extends JFrame {

    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private UserController userController;
    private DietController dietController;
    private WorkoutController workoutController;
    private ProgressController progressController;
    private User currentUser;

    public DashboardFrame() {
        this.userController = new UserController();
        this.dietController = new DietController();
        this.workoutController = new WorkoutController();
        this.progressController = new ProgressController();
        this.currentUser = userController.getCurrentUser();

        initializeUI();
        loadDashboardHome();
    }

    private void initializeUI() {
        setTitle(Constants.APP_NAME);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        setLocationRelativeTo(null);

        // Main container
        JPanel mainContainer = UIUtil.createStyledPanel();
        mainContainer.setLayout(new BorderLayout());

        // Sidebar
        sidebarPanel = createSidebar();
        mainContainer.add(sidebarPanel, BorderLayout.WEST);

        // Content area
        contentPanel = UIUtil.createStyledPanel();
        contentPanel.setLayout(new BorderLayout());
        mainContainer.add(contentPanel, BorderLayout.CENTER);

        setContentPane(mainContainer);
    }

    /**
     * Create sidebar navigation panel
     */
    private JPanel createSidebar() {
        JPanel sidebar = UIUtil.createCardPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(Constants.SIDEBAR_WIDTH, getHeight()));
        sidebar.setBorder(UIUtil.createEmptyBorder(15));

        // User info section
        JLabel userLabel = UIUtil.createHeadingLabel(currentUser.getFullName());
        JLabel roleLabel = UIUtil.createStyledLabel("Role: " + currentUser.getRole());
        sidebar.add(userLabel);
        sidebar.add(roleLabel);
        sidebar.add(Box.createVerticalStrut(20));

        // Navigation buttons
        addNavButton(sidebar, "📊 Dashboard", e -> loadDashboardHome());
        addNavButton(sidebar, "👤 Profile", e -> loadProfile());
        addNavButton(sidebar, "🍎 Diet Plans", e -> loadDietPlans());
        addNavButton(sidebar, "💪 Workouts", e -> loadWorkouts());
        addNavButton(sidebar, "📈 Progress", e -> loadProgress());
        addNavButton(sidebar, "📋 Reports", e -> loadReports());

        sidebar.add(Box.createVerticalGlue());

        // Logout button
        JButton logoutBtn = UIUtil.createStyledButton("🚪 Logout");
        logoutBtn.setBackground(Constants.DANGER_COLOR);
        logoutBtn.addActionListener(e -> {
            userController.logout();
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
            dispose();
        });
        sidebar.add(logoutBtn);

        return sidebar;
    }

    /**
     * Add navigation button to sidebar
     */
    private void addNavButton(JPanel sidebar, String label, java.awt.event.ActionListener action) {
        JButton button = UIUtil.createStyledButton(label);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(Constants.SIDEBAR_WIDTH - 30, Constants.BUTTON_HEIGHT));
        button.addActionListener(action);
        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(10));
    }

    /**
     * Load dashboard home view
     */
    private void loadDashboardHome() {
        contentPanel.removeAll();

        JPanel mainPanel = UIUtil.createStyledPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(UIUtil.createEmptyBorder(Constants.PADDING));

        // Title
        JLabel titleLabel = UIUtil.createTitleLabel("Welcome, " + currentUser.getFullName());
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // Statistics cards
        JPanel statsPanel = UIUtil.createStyledPanel();
        statsPanel.setLayout(new GridLayout(2, 3, 15, 15));

        statsPanel.add(createStatCard("Current Weight", String.format("%.2f kg", currentUser.getCurrentWeightKg())));
        statsPanel.add(createStatCard("Target Weight", String.format("%.2f kg", currentUser.getTargetWeightKg())));
        statsPanel.add(createStatCard("BMI", String.format("%.2f", currentUser.calculateBMI())));
        statsPanel.add(createStatCard("Active Diet Plans", String.valueOf(dietController.getUserDietPlans(currentUser.getUserId()).size())));
        statsPanel.add(createStatCard("Active Workouts", String.valueOf(workoutController.getUserWorkouts(currentUser.getUserId()).size())));
        statsPanel.add(createStatCard("BMI Category", userController.getBMICategory(currentUser.calculateBMI())));

        mainPanel.add(statsPanel);
        mainPanel.add(Box.createVerticalStrut(20));

        // Quick actions
        JPanel quickActionsPanel = UIUtil.createStyledPanel();
        quickActionsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));

        JButton logProgressBtn = UIUtil.createStyledButton("Log Today's Progress");
        logProgressBtn.addActionListener(e -> showLogProgressDialog());
        quickActionsPanel.add(logProgressBtn);

        JButton createDietPlanBtn = UIUtil.createStyledButton("Create Diet Plan");
        createDietPlanBtn.addActionListener(e -> showCreateDietPlanDialog());
        quickActionsPanel.add(createDietPlanBtn);

        JButton createWorkoutBtn = UIUtil.createStyledButton("Create Workout");
        createWorkoutBtn.addActionListener(e -> showCreateWorkoutDialog());
        quickActionsPanel.add(createWorkoutBtn);

        mainPanel.add(quickActionsPanel);

        contentPanel.add(new JScrollPane(mainPanel), BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /**
     * Create statistic card
     */
    private JPanel createStatCard(String label, String value) {
        JPanel card = UIUtil.createCardPanel();
        card.setLayout(new GridLayout(2, 1));
        card.setBorder(UIUtil.createEmptyBorder(15));

        JLabel labelComp = UIUtil.createStyledLabel(label);
        labelComp.setFont(Constants.FONT_SMALL);
        labelComp.setForeground(Constants.TEXT_SECONDARY);

        JLabel valueComp = UIUtil.createHeadingLabel(value);
        valueComp.setForeground(Constants.SECONDARY_COLOR);

        card.add(labelComp);
        card.add(valueComp);

        return card;
    }

    /**
     * Load profile view
     */
    private void loadProfile() {
        contentPanel.removeAll();

        JPanel panel = UIUtil.createStyledPanel();
        panel.setLayout(new GridLayout(10, 2, 10, 10));
        panel.setBorder(UIUtil.createEmptyBorder(20));

        // Add user information
        addProfileField(panel, "Username:", currentUser.getUsername());
        addProfileField(panel, "Email:", currentUser.getEmail());
        addProfileField(panel, "Full Name:", currentUser.getFullName());
        addProfileField(panel, "Age:", String.valueOf(currentUser.getAge()));
        addProfileField(panel, "Gender:", currentUser.getGender());
        addProfileField(panel, "Height:", String.format("%.2f cm", currentUser.getHeightCm()));
        addProfileField(panel, "Current Weight:", String.format("%.2f kg", currentUser.getCurrentWeightKg()));
        addProfileField(panel, "Target Weight:", String.format("%.2f kg", currentUser.getTargetWeightKg()));
        addProfileField(panel, "Activity Level:", currentUser.getActivityLevel());

        JButton editBtn = UIUtil.createStyledButton("Edit Profile");
        editBtn.addActionListener(e -> UIUtil.showInfoDialog(this, "Edit feature coming soon", "Info"));
        panel.add(editBtn);

        contentPanel.add(new JScrollPane(panel), BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void addProfileField(JPanel panel, String label, String value) {
        JLabel labelComp = UIUtil.createStyledLabel(label);
        JLabel valueComp = UIUtil.createStyledLabel(value);
        valueComp.setForeground(Constants.SECONDARY_COLOR);
        panel.add(labelComp);
        panel.add(valueComp);
    }

    /**
     * Load diet plans view
     */
    private void loadDietPlans() {
        contentPanel.removeAll();
        JPanel panel = UIUtil.createStyledPanel();
        panel.add(UIUtil.createHeadingLabel("Diet Plans - Feature coming soon"));
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /**
     * Load workouts view
     */
    private void loadWorkouts() {
        contentPanel.removeAll();
        JPanel panel = UIUtil.createStyledPanel();
        panel.add(UIUtil.createHeadingLabel("Workouts - Feature coming soon"));
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /**
     * Load progress view
     */
    private void loadProgress() {
        contentPanel.removeAll();
        JPanel panel = UIUtil.createStyledPanel();
        panel.add(UIUtil.createHeadingLabel("Progress Tracking - Feature coming soon"));
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /**
     * Load reports view
     */
    private void loadReports() {
        contentPanel.removeAll();
        JPanel panel = UIUtil.createStyledPanel();
        panel.add(UIUtil.createHeadingLabel("Reports - Feature coming soon"));
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /**
     * Show log progress dialog
     */
    private void showLogProgressDialog() {
        JDialog dialog = new JDialog(this, "Log Progress", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        JPanel panel = UIUtil.createStyledPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 10));
        panel.setBorder(UIUtil.createEmptyBorder(15));

        JSpinner weightSpinner = new JSpinner(new SpinnerNumberModel(currentUser.getCurrentWeightKg(), 20.0, 300.0, 0.1));
        JSpinner caloriesSpinner = new JSpinner(new SpinnerNumberModel(2000, 500, 5000, 100));
        JSpinner waterSpinner = new JSpinner(new SpinnerNumberModel(2000, 0, 10000, 100));
        JSpinner sleepSpinner = new JSpinner(new SpinnerNumberModel(8.0, 0.0, 24.0, 0.5));
        JTextField moodField = UIUtil.createStyledTextField(15);

        addLabeledField(panel, "Weight (kg):", weightSpinner);
        addLabeledField(panel, "Calories Consumed:", caloriesSpinner);
        addLabeledField(panel, "Water Intake (ml):", waterSpinner);
        addLabeledField(panel, "Sleep Hours:", sleepSpinner);
        addLabeledField(panel, "Mood:", moodField);

        JButton submitBtn = UIUtil.createStyledButton("Save Progress");
        submitBtn.addActionListener(e -> {
            progressController.logProgress(
                    currentUser.getUserId(),
                    (double) weightSpinner.getValue(),
                    (Integer) caloriesSpinner.getValue(),
                    0,
                    (Integer) waterSpinner.getValue(),
                    (double) sleepSpinner.getValue(),
                    moodField.getText()
            );
            UIUtil.showInfoDialog(dialog, "Progress logged successfully!", "Success");
            dialog.dispose();
        });

        panel.add(submitBtn);
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

    /**
     * Show create diet plan dialog
     */
    private void showCreateDietPlanDialog() {
        UIUtil.showInfoDialog(this, "Create Diet Plan feature coming soon", "Info");
    }

    /**
     * Show create workout dialog
     */
    private void showCreateWorkoutDialog() {
        UIUtil.showInfoDialog(this, "Create Workout feature coming soon", "Info");
    }

    private void addLabeledField(JPanel panel, String label, Component component) {
        panel.add(UIUtil.createStyledLabel(label));
        panel.add(component);
    }
}
