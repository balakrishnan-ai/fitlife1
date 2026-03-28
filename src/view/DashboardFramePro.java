package view;

import controller.DietController;
import controller.ProgressController;
import controller.UserController;
import controller.WorkoutController;
import model.DietPlan;
import model.Exercise;
import model.Progress;
import model.User;
import model.Workout;
import theme.ThemeManager;
import theme.UIStyler;
import util.Constants;

import javax.swing.*;
import javax.swing.Timer;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.util.*;
import java.util.List;

/**
 * Professional Dashboard Frame for FitLife
 * Enhanced with animated backgrounds, vector icons, and modern UI effects.
 */
public class DashboardFramePro extends JFrame {
    private static final String CARD_DASHBOARD = "dashboard";
    private static final String CARD_WORKOUTS = "workouts";
    private static final String CARD_NUTRITION = "nutrition";
    private static final String CARD_PROGRESS = "progress";
    private static final String CARD_GOALS = "goals";
    private static final String CARD_REPORTS = "reports";
    private static final String CARD_SETTINGS = "settings";

    private final UserController userController;
    private final WorkoutController workoutController;
    private final DietController dietController;
    private final ProgressController progressController;

    private User currentUser;

    private AnimatedBackgroundPanel mainBackgroundPanel;
    private JPanel contentPanel;
    private JPanel cardsPanel;
    private CardLayout contentLayout;
    private JLabel headerTitle;

    private List<Exercise> sampleExercises;
    private final String[] exerciseCategories = {"All", "Yoga", "Legs", "Belly", "Arm", "Full Body"};
    private String selectedCategory = "All";

    public DashboardFramePro(User user) {
        this.userController = new UserController();
        this.workoutController = new WorkoutController();
        this.dietController = new DietController();
        this.progressController = new ProgressController();

        this.currentUser = user != null ? user : userController.getCurrentUser();
        if (this.currentUser == null) {
            this.currentUser = new User();
            this.currentUser.setFullName("Guest");
        }

        initializeSampleExercises();
        initializeFrame();
        createUI();
    }

    private void initializeSampleExercises() {
        sampleExercises = new ArrayList<>();
        sampleExercises.add(createExercise("Upward-Facing Dog", "Yoga backbend stretch", "Yoga", "Beginner", "Back", "None", 60));
        sampleExercises.add(createExercise("Downward-Facing Dog", "Full-body yoga stretch", "Yoga", "Beginner", "Full Body", "None", 60));
        sampleExercises.add(createExercise("Plank Pose", "Core strengthening hold", "Full Body", "Intermediate", "Core", "None", 90));
        sampleExercises.add(createExercise("Standing Squads", "Lower body strength", "Legs", "Beginner", "Legs", "None", 45));
        sampleExercises.add(createExercise("Backside Leg Stretching", "Hamstring stretch", "Legs", "Beginner", "Legs", "None", 45));
        sampleExercises.add(createExercise("Cross High Knee Touches", "Cardio leg workout", "Legs", "Intermediate", "Legs", "None", 40));
    }

    private Exercise createExercise(String name, String description, String category, String difficulty,
                                    String muscleGroups, String equipment, int durationSeconds) {
        Exercise e = new Exercise();
        e.setName(name);
        e.setDescription(description);
        e.setCategory(category);
        e.setDifficultyLevel(difficulty);
        e.setMuscleGroups(muscleGroups);
        e.setEquipmentNeeded(equipment);
        e.setDurationSeconds(durationSeconds);
        e.setImageUrl(null);
        return e;
    }

    private void initializeFrame() {
        setTitle("FitLife Pro - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 850);
        setLocationRelativeTo(null);
        setResizable(true);
    }

    private void createUI() {
        // Main animated background container
        mainBackgroundPanel = new AnimatedBackgroundPanel();
        mainBackgroundPanel.setLayout(new BorderLayout());

        // Glassmorphism Sidebar
        JPanel sidebar = createSidebar();
        sidebar.setOpaque(false);
        
        // Content Area (transparent to show background)
        contentPanel = createContent();
        contentPanel.setOpaque(false);

        mainBackgroundPanel.add(sidebar, BorderLayout.WEST);
        mainBackgroundPanel.add(contentPanel, BorderLayout.CENTER);

        setContentPane(mainBackgroundPanel);

        // Start animation
        mainBackgroundPanel.startAnimation();

        switchTo(CARD_DASHBOARD);
    }

    // --- Custom Vector Icons Factory ---
    private Icon createIcon(String type, int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

                int s = getIconWidth();
                int cx = x + s/2;
                int cy = y + s/2;

                switch(type) {
                    case "dashboard":
                        // 4 squares grid
                        g2.fillRect(cx - 8, cy - 8, 6, 6);
                        g2.fillRect(cx + 2, cy - 8, 6, 6);
                        g2.fillRect(cx - 8, cy + 2, 6, 6);
                        g2.fillRect(cx + 2, cy + 2, 6, 6);
                        break;
                    case "workout":
                        // Dumbbell
                        g2.drawLine(cx - 8, cy, cx + 8, cy);
                        g2.drawRect(cx - 10, cy - 4, 4, 8);
                        g2.drawRect(cx + 6, cy - 4, 4, 8);
                        break;
                    case "nutrition":
                        // Apple
                        g2.drawOval(cx - 7, cy - 5, 14, 14);
                        g2.drawArc(cx - 1, cy - 12, 6, 8, 0, 90);
                        break;
                    case "progress":
                        // Chart
                        g2.drawRect(cx - 8, cy - 8, 16, 16);
                        g2.drawLine(cx - 8, cy + 4, cx - 2, cy);
                        g2.drawLine(cx - 2, cy, cx + 2, cy - 4);
                        g2.drawLine(cx + 2, cy - 4, cx + 8, cy - 2);
                        break;
                    case "goals":
                        // Target
                        g2.drawOval(cx - 8, cy - 8, 16, 16);
                        g2.drawOval(cx - 4, cy - 4, 8, 8);
                        g2.fillOval(cx - 1, cy - 1, 2, 2);
                        break;
                    case "reports":
                        // Document
                        g2.drawRect(cx - 7, cy - 9, 14, 18);
                        g2.drawLine(cx - 4, cy - 4, cx + 4, cy - 4);
                        g2.drawLine(cx - 4, cy, cx + 4, cy);
                        g2.drawLine(cx - 4, cy + 4, cx + 1, cy + 4);
                        break;
                    case "settings":
                        // Gear
                        Path2D p = new Path2D.Double();
                        for (int i = 0; i < 6; i++) {
                            double angle = i * 60 * Math.PI / 180;
                            double x1 = cx + 8 * Math.cos(angle);
                            double y1 = cy + 8 * Math.sin(angle);
                            if (i == 0) p.moveTo(x1, y1); else p.lineTo(x1, y1);
                            double a2 = angle + 30 * Math.PI / 180;
                            p.lineTo(cx + 4 * Math.cos(a2), cy + 4 * Math.sin(a2));
                        }
                        p.closePath();
                        g2.draw(p);
                        g2.drawOval(cx - 3, cy - 3, 6, 6);
                        break;
                }
                g2.dispose();
            }

            @Override
            public int getIconWidth() { return size; }

            @Override
            public int getIconHeight() { return size; }
        };
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Glass effect background
                Color base = ThemeManager.getSurface();
                g2d.setColor(new Color(base.getRed(), base.getGreen(), base.getBlue(), 230));
                g2d.fillRect(0, 0, getWidth(), getHeight());

                // Subtle right border glow
                g2d.setColor(new Color(ThemeManager.getPrimary().getRed(), ThemeManager.getPrimary().getGreen(), ThemeManager.getPrimary().getBlue(), 50));
                g2d.setStroke(new BasicStroke(2f));
                g2d.drawLine(getWidth() - 1, 0, getWidth() - 1, getHeight());
                g2d.dispose();
            }
        };

        sidebar.setPreferredSize(new Dimension(260, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));

        // Logo/Brand
        JLabel logo = new JLabel("FitLife Pro");
        logo.setFont(ThemeManager.Fonts.TITLE_SMALL.deriveFont(Font.BOLD, 22f));
        logo.setForeground(ThemeManager.getPrimary());
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(logo);
        
        JLabel logoSub = new JLabel("Premium Fitness Suite");
        logoSub.setFont(ThemeManager.Fonts.BODY_SMALL);
        logoSub.setForeground(ThemeManager.getTextSecondary());
        logoSub.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(logoSub);
        
        sidebar.add(Box.createVerticalStrut(40));

        // Menu Items
        addSidebarButton(sidebar, "Dashboard", CARD_DASHBOARD, "dashboard");
        addSidebarButton(sidebar, "Workouts", CARD_WORKOUTS, "workout");
        addSidebarButton(sidebar, "Nutrition", CARD_NUTRITION, "nutrition");
        addSidebarButton(sidebar, "Progress", CARD_PROGRESS, "progress");
        addSidebarButton(sidebar, "Goals", CARD_GOALS, "goals");
        addSidebarButton(sidebar, "Reports", CARD_REPORTS, "reports");
        addSidebarButton(sidebar, "Settings", CARD_SETTINGS, "settings");

        sidebar.add(Box.createVerticalGlue());

        // Logout Button
        JButton logoutBtn = UIStyler.createDangerButton("Logout");
        logoutBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        logoutBtn.setMaximumSize(new Dimension(220, 45));
        logoutBtn.addActionListener(e -> {
            userController.logout();
            mainBackgroundPanel.stopAnimation();
            SwingUtilities.invokeLater(() -> {
                LoginFrame login = new LoginFrame();
                login.setVisible(true);
                dispose();
            });
        });
        sidebar.add(logoutBtn);

        return sidebar;
    }

    private void addSidebarButton(JPanel sidebar, String label, String cardKey, String iconType) {
        JButton button = new JButton(label) {
            private boolean hovered = false;
            {
                setFont(ThemeManager.Fonts.BODY.deriveFont(Font.PLAIN, 15f));
                setForeground(ThemeManager.getTextPrimary());
                setFocusPainted(false);
                setContentAreaFilled(false);
                setOpaque(false);
                setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
                setAlignmentX(Component.LEFT_ALIGNMENT);
                setMaximumSize(new Dimension(220, 45));
                setCursor(new Cursor(Cursor.HAND_CURSOR));
                setLayout(new BorderLayout());
                
                setIcon(createIcon(iconType, 20, ThemeManager.getTextPrimary()));
                setHorizontalAlignment(SwingConstants.LEFT);
                setIconTextGap(15);

                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
                    @Override
                    public void mouseExited(MouseEvent e) { hovered = false; repaint(); }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (hovered) {
                    g2.setColor(ThemeManager.getHover());
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    // Set icon color on hover
                    setIcon(createIcon(iconType, 20, ThemeManager.getPrimary()));
                    setForeground(ThemeManager.getPrimary());
                } else {
                    setIcon(createIcon(iconType, 20, ThemeManager.getTextSecondary()));
                    setForeground(ThemeManager.getTextPrimary());
                }
                
                super.paintComponent(g);
                g2.dispose();
            }
        };

        button.addActionListener(e -> switchTo(cardKey));
        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(5));
    }

    private JPanel createContent() {
        JPanel content = new JPanel(new BorderLayout());
        content.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Header
        JPanel header = createHeader();
        content.add(header, BorderLayout.NORTH);

        // Content cards
        contentLayout = new CardLayout();
        cardsPanel = new JPanel(contentLayout);
        cardsPanel.setOpaque(false);

        // Add fade transitions to panels
        cardsPanel.add(createDashboardPanel(), CARD_DASHBOARD);
        cardsPanel.add(createWorkoutsPanel(), CARD_WORKOUTS);
        cardsPanel.add(createNutritionPanel(), CARD_NUTRITION);
        cardsPanel.add(createProgressPanel(), CARD_PROGRESS);
        cardsPanel.add(createGoalsPanel(), CARD_GOALS);
        cardsPanel.add(createReportsPanel(), CARD_REPORTS);
        cardsPanel.add(createSettingsPanel(), CARD_SETTINGS);

        content.add(cardsPanel, BorderLayout.CENTER);

        return content;
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 25, 0));

        // Title
        headerTitle = UIStyler.createTitleLabel("Welcome, " + currentUser.getFullName() + "! 👋");
        headerTitle.setFont(ThemeManager.Fonts.TITLE_LARGE.deriveFont(Font.BOLD, 28f));

        // Right side controls
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        controls.setOpaque(false);

        JButton themeToggle = new JButton(ThemeManager.isDarkMode() ? "☀️ Light" : "🌙 Dark");
        themeToggle.setFont(ThemeManager.Fonts.BODY);
        themeToggle.setBackground(ThemeManager.getPrimary());
        themeToggle.setForeground(Color.WHITE);
        themeToggle.setBorder(null);
        themeToggle.setFocusPainted(false);
        themeToggle.setPreferredSize(new Dimension(110, 38));
        themeToggle.setCursor(new Cursor(Cursor.HAND_CURSOR));
        themeToggle.addActionListener(e -> {
            ThemeManager.setDarkMode(!ThemeManager.isDarkMode());
            themeToggle.setText(ThemeManager.isDarkMode() ? "☀️ Light" : "🌙 Dark");
            SwingUtilities.updateComponentTreeUI(this);
        });

        controls.add(themeToggle);
        header.add(headerTitle, BorderLayout.WEST);
        header.add(controls, BorderLayout.EAST);

        return header;
    }

    private void switchTo(String card) {
        if (contentLayout != null && cardsPanel != null) {
            // Fade out current card
            Timer fadeOut = new Timer(20, null);
            fadeOut.addActionListener(new ActionListener() {
                float opacity = 1.0f;
                @Override
                public void actionPerformed(ActionEvent e) {
                    opacity -= 0.1f;
                    cardsPanel.setOpaque(false);
                    // We cannot easily fade opaque components, so we just switch quickly
                    if (opacity <= 0) {
                        ((Timer)e.getSource()).stop();
                        contentLayout.show(cardsPanel, card);
                    }
                }
            });
            fadeOut.start();
        }

        // Update header title
        switch (card) {
            case CARD_DASHBOARD: headerTitle.setText("Welcome, " + currentUser.getFullName() + "!"); break;
            case CARD_WORKOUTS: headerTitle.setText("Your Workout Plans"); refreshWorkouts(); break;
            case CARD_NUTRITION: headerTitle.setText("Nutrition Plans"); refreshDietPlans(); break;
            case CARD_PROGRESS: headerTitle.setText("Progress Tracker"); refreshProgress(); break;
            case CARD_GOALS: headerTitle.setText("Goals & Milestones"); break;
            case CARD_REPORTS: headerTitle.setText("Reports"); break;
            case CARD_SETTINGS: headerTitle.setText("Settings"); break;
            default: headerTitle.setText("FitLife Pro");
        }
    }

    // --- Dashboard Panel with Animated Cards ---
    private JPanel createDashboardPanel() {
        JPanel dashboard = new JPanel();
        dashboard.setLayout(new BoxLayout(dashboard, BoxLayout.Y_AXIS));
        dashboard.setOpaque(false);

        // Top stats row
        JPanel statsRow = new JPanel(new GridLayout(1, 4, 20, 0));
        statsRow.setOpaque(false);
        statsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));

        Workout activeWorkout = workoutController.getActiveWorkout(currentUser.getUserId());
        DietPlan activeDiet = dietController.getActiveDietPlan(currentUser.getUserId());
        List<Progress> recentProgress = progressController.getRecentProgress(currentUser.getUserId(), 7);

        statsRow.add(createStatCard("Workouts", String.valueOf(workoutController.getUserWorkouts(currentUser.getUserId()).size()), "Active Plans", ThemeManager.getPrimary()));
        statsRow.add(createStatCard("Diet Plans", String.valueOf(dietController.getUserDietPlans(currentUser.getUserId()).size()), "Active", ThemeManager.getAccent()));
        statsRow.add(createStatCard("Weight", String.format("%.1f kg", currentUser.getCurrentWeightKg()), "Current", ThemeManager.getSuccess()));
        statsRow.add(createStatCard("Recent Logs", String.valueOf(recentProgress.size()), "Last 7 days", ThemeManager.getWarning()));

        dashboard.add(statsRow);
        dashboard.add(Box.createVerticalStrut(25));

        // Quick actions
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        actions.setOpaque(false);
        actions.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JButton addWorkout = UIStyler.createPrimaryButton("+ Workout");
        addWorkout.addActionListener(e -> openAddWorkoutDialog());
        JButton addDiet = UIStyler.createSecondaryButton("+ Diet Plan");
        addDiet.addActionListener(e -> openAddDietDialog());
        JButton logProgress = UIStyler.createSuccessButton("+ Log Progress");
        logProgress.addActionListener(e -> openLogProgressDialog());

        actions.add(addWorkout);
        actions.add(addDiet);
        actions.add(logProgress);
        dashboard.add(actions);
        dashboard.add(Box.createVerticalStrut(15));

        // Overview section
        JPanel overviewRow = new JPanel(new GridLayout(1, 2, 20, 0));
        overviewRow.setOpaque(false);
        overviewRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 350));

        overviewRow.add(createWorkoutSummaryCard(activeWorkout));
        overviewRow.add(createProgressChartCard(recentProgress));

        dashboard.add(overviewRow);

        return dashboard;
    }

    private JPanel createStatCard(String title, String value, String subtitle, Color color) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Shadow
                g2d.setColor(new Color(0, 0, 0, 20));
                g2d.fillRoundRect(3, 3, getWidth()-1, getHeight()-1, 15, 15);
                
                // Card body with gradient
                Point2D start = new Point2D.Float(0, 0);
                Point2D end = new Point2D.Float(getWidth(), getHeight());
                GradientPaint gradient = new GradientPaint(start, color, end, color.darker());
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
                
                g2d.dispose();
            }
        };
        
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(ThemeManager.Fonts.BODY_SMALL);
        titleLabel.setForeground(new Color(255, 255, 255, 200));
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(ThemeManager.Fonts.TITLE_LARGE.deriveFont(Font.BOLD, 32f));
        valueLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(ThemeManager.Fonts.BODY_SMALL);
        subtitleLabel.setForeground(new Color(255, 255, 255, 180));
        
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(valueLabel);
        card.add(Box.createVerticalStrut(3));
        card.add(subtitleLabel);
        
        return card;
    }

    private JPanel createWorkoutSummaryCard(Workout activeWorkout) {
        JPanel cardPanel = new JPanel(new BorderLayout(10, 10));
        cardPanel.setOpaque(false);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        ModernCard card = new ModernCard();
        card.setLayout(new BorderLayout(15, 15));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = UIStyler.createSubtitleLabel("Active Workout");
        title.setFont(ThemeManager.Fonts.BODY.deriveFont(Font.BOLD, 16f));
        card.add(title, BorderLayout.NORTH);

        if (activeWorkout != null) {
            JPanel body = new JPanel(new GridLayout(4, 1, 5, 5));
            body.setOpaque(false);
            body.add(UIStyler.createBodyLabel("Name: " + activeWorkout.getPlanName()));
            body.add(UIStyler.createBodyLabel("Type: " + activeWorkout.getWorkoutType()));
            body.add(UIStyler.createBodyLabel("Duration: " + activeWorkout.getDurationMinutes() + " min"));
            body.add(UIStyler.createBodyLabel("Difficulty: " + activeWorkout.getDifficultyLevel()));
            card.add(body, BorderLayout.CENTER);

            JButton openBtn = UIStyler.createPrimaryButton("View Details");
            openBtn.addActionListener(e -> switchTo(CARD_WORKOUTS));
            card.add(openBtn, BorderLayout.SOUTH);
        } else {
            card.add(UIStyler.createSecondaryLabel("No active workout plan found."), BorderLayout.CENTER);
        }

        cardPanel.add(card);
        return cardPanel;
    }

    private JPanel createProgressChartCard(List<Progress> recentProgress) {
        JPanel cardPanel = new JPanel(new BorderLayout(10, 10));
        cardPanel.setOpaque(false);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        ModernCard card = new ModernCard();
        card.setLayout(new BorderLayout(15, 15));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = UIStyler.createSubtitleLabel("Weight Trend");
        title.setFont(ThemeManager.Fonts.BODY.deriveFont(Font.BOLD, 16f));
        card.add(title, BorderLayout.NORTH);

        JPanel chartPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (recentProgress == null || recentProgress.isEmpty()) return;

                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);

                int padding = 20;
                int w = getWidth() - padding * 2;
                int h = getHeight() - padding * 2;

                double min = recentProgress.stream().mapToDouble(Progress::getWeightKg).min().orElse(0);
                double max = recentProgress.stream().mapToDouble(Progress::getWeightKg).max().orElse(1);
                double range = Math.max(1, max - min);

                // Draw Grid Lines
                g2.setColor(new Color(200, 200, 200, 50));
                g2.setStroke(new BasicStroke(1f));
                for(int i=0; i<=4; i++) {
                    int y = padding + (h/4)*i;
                    g2.drawLine(padding, y, getWidth()-padding, y);
                }

                // Draw Data Line
                GeneralPath path = new GeneralPath();
                int x = padding;
                int pointSize = 8;

                for (int i = 0; i < recentProgress.size(); i++) {
                    Progress p = recentProgress.get(i);
                    double normalized = (p.getWeightKg() - min) / range;
                    int barHeight = (int) (normalized * h);
                    int y = padding + (h - barHeight);
                    
                    if (i == 0) path.moveTo(x, y);
                    else path.lineTo(x, y);

                    // Draw Point
                    g2.setColor(ThemeManager.getPrimary());
                    g2.fillOval(x - pointSize/2, y - pointSize/2, pointSize, pointSize);

                    x += (w / Math.max(1, (recentProgress.size() - 1)));
                }
                
                // Draw Path
                g2.setColor(ThemeManager.getPrimary());
                g2.setStroke(new BasicStroke(2f));
                g2.draw(path);
            }
        };

        chartPanel.setOpaque(false);
        card.add(chartPanel, BorderLayout.CENTER);

        cardPanel.add(card);
        return cardPanel;
    }
    
    // ... (Keep existing logic methods like createWorkoutsPanel, createNutritionPanel, etc. - wrapped in ModernCard where appropriate) ...
    // For brevity, I will include the wrapper for the panels but omit the deep logic inside dialogs if unchanged.
    
    private JPanel createWorkoutsPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        JLabel title = UIStyler.createTitleLabel("Exercises");
        topBar.add(title, BorderLayout.WEST);

        JButton addExerciseBtn = UIStyler.createPrimaryButton("+ Add Exercise");
        addExerciseBtn.addActionListener(e -> openAddExerciseDialog());
        topBar.add(addExerciseBtn, BorderLayout.EAST);

        panel.add(topBar, BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        content.add(createTodaysWorkoutCard());
        content.add(Box.createVerticalStrut(15));

        content.add(createCategorySelector());
        content.add(Box.createVerticalStrut(10));

        JPanel listContainer = new JPanel();
        listContainer.setLayout(new BoxLayout(listContainer, BoxLayout.Y_AXIS));
        listContainer.setOpaque(false);

        JScrollPane scroll = new JScrollPane(listContainer);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);

        content.add(scroll);
        panel.add(content, BorderLayout.CENTER);

        panel.putClientProperty("exerciseList", listContainer);
        refreshExercises(listContainer);

        return panel;
    }
    
    private JPanel createNutritionPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);

        JLabel title = UIStyler.createTitleLabel("Nutrition Plans");
        topBar.add(title, BorderLayout.WEST);

        JButton addBtn = UIStyler.createPrimaryButton("+ Add Diet Plan");
        addBtn.addActionListener(e -> openAddDietDialog());
        topBar.add(addBtn, BorderLayout.EAST);

        panel.add(topBar, BorderLayout.NORTH);

        JPanel listContainer = new JPanel();
        listContainer.setLayout(new BoxLayout(listContainer, BoxLayout.Y_AXIS));
        listContainer.setOpaque(false);

        JScrollPane scroll = new JScrollPane(listContainer);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);

        panel.add(scroll, BorderLayout.CENTER);

        panel.putClientProperty("dietList", listContainer);
        refreshDietPlans(listContainer);

        return panel;
    }
    
    private JPanel createProgressPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);

        JLabel title = UIStyler.createTitleLabel("Progress Tracker");
        topBar.add(title, BorderLayout.WEST);

        JButton logBtn = UIStyler.createPrimaryButton("+ Log Progress");
        logBtn.addActionListener(e -> openLogProgressDialog());
        topBar.add(logBtn, BorderLayout.EAST);

        panel.add(topBar, BorderLayout.NORTH);

        ModernCard tableCard = new ModernCard(new BorderLayout());
        tableCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        String[] columns = new String[]{"Date", "Weight", "Calories", "Water (ml)", "Sleep"};
        Object[][] data = new Object[0][columns.length];
        JTable table = new JTable(data, columns);
        table.setFillsViewportHeight(true);
        table.setShowGrid(false);
        table.setRowHeight(30);
        table.setBackground(ThemeManager.getSurface());
        table.setForeground(ThemeManager.getTextPrimary());
        table.setFont(ThemeManager.Fonts.BODY);
        table.setEnabled(false);
        
        tableCard.add(new JScrollPane(table), BorderLayout.CENTER);

        panel.add(tableCard, BorderLayout.CENTER);
        panel.putClientProperty("progressTable", table);

        refreshProgress();

        return panel;
    }
    
    private JPanel createGoalsPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);

        JLabel title = UIStyler.createTitleLabel("Goals & Milestones");
        panel.add(title, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridLayout(2, 2, 20, 20));
        content.setOpaque(false);

        content.add(createGoalOverviewCard("Weight Goal", "Track weight changes and stay on target.", 75));
        content.add(createGoalOverviewCard("Workout Streak", "Keep a consistent workout routine.", 60));
        content.add(createGoalOverviewCard("Hydration", "Drink water regularly to stay energized.", 90));
        content.add(createGoalOverviewCard("Nutrition", "Follow your meal plans for best results.", 40));

        panel.add(content, BorderLayout.CENTER);

        return panel;
    }
    
    private JPanel createGoalOverviewCard(String title, String description, int progress) {
        ModernCard card = new ModernCard(new BorderLayout(10, 10));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = UIStyler.createSubtitleLabel(title);
        titleLabel.setFont(ThemeManager.Fonts.BODY.deriveFont(Font.BOLD));
        card.add(titleLabel, BorderLayout.NORTH);

        card.add(UIStyler.createSecondaryLabel(description), BorderLayout.CENTER);

        JProgressBar progressBar = new JProgressBar(0, 100) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Background
                g2.setColor(new Color(200, 200, 200, 50));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 5, 5);
                
                // Progress
                int width = (int) (getWidth() * (getPercentComplete()));
                GradientPaint gp = new GradientPaint(0, 0, ThemeManager.getPrimary(), getWidth(), 0, ThemeManager.getAccent());
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, width, getHeight(), 5, 5);
                g2.dispose();
            }
        };
        progressBar.setValue(progress);
        progressBar.setStringPainted(true);
        progressBar.setString(progress + "%");
        progressBar.setOpaque(false);
        progressBar.setPreferredSize(new Dimension(0, 10));
        progressBar.setForeground(Color.WHITE);
        progressBar.setFont(ThemeManager.Fonts.BODY_SMALL);
        
        card.add(progressBar, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);

        JLabel title = UIStyler.createTitleLabel("Reports");
        panel.add(title, BorderLayout.NORTH);

        ModernCard card = new ModernCard(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextArea reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setOpaque(false);
        reportArea.setForeground(ThemeManager.getTextPrimary());
        reportArea.setFont(ThemeManager.Fonts.BODY);
        reportArea.setText("Generate reports based on your workouts, diet, and progress.\n\n" +
                "In future updates, you will be able to export PDF summaries and track trends.");

        card.add(reportArea, BorderLayout.CENTER);
        panel.add(card, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createSettingsPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);

        JLabel title = UIStyler.createTitleLabel("Settings");
        panel.add(title, BorderLayout.NORTH);

        ModernCard formCard = new ModernCard();
        formCard.setLayout(new GridLayout(0, 2, 15, 15));
        formCard.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JTextField fullName = new JTextField(currentUser.getFullName());
        JTextField email = new JTextField(currentUser.getEmail());
        JTextField username = new JTextField(currentUser.getUsername());

        formCard.add(UIStyler.createSecondaryLabel("Full Name"));
        formCard.add(fullName);
        formCard.add(UIStyler.createSecondaryLabel("Email"));
        formCard.add(email);
        formCard.add(UIStyler.createSecondaryLabel("Username"));
        formCard.add(username);

        JButton saveBtn = UIStyler.createPrimaryButton("Save Changes");
        saveBtn.addActionListener(e -> {
            currentUser.setFullName(fullName.getText());
            currentUser.setEmail(email.getText());
            currentUser.setUsername(username.getText());
            String result = userController.updateProfile(currentUser);
            JOptionPane.showMessageDialog(this, result);
        });

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);
        bottom.add(saveBtn);

        panel.add(formCard, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    // --- Helper methods for finding components and data refresh (unchanged logic, just cleaner calls) ---
    private void refreshWorkouts() {
        Component comp = findComponentByClientProperty(contentPanel, "workoutList");
        if (comp instanceof JPanel) refreshWorkouts((JPanel) comp);
    }

    private void refreshWorkouts(JPanel listContainer) {
        listContainer.removeAll();
        List<Workout> workouts = workoutController.getUserWorkouts(currentUser.getUserId());
        if (workouts.isEmpty()) {
            listContainer.add(UIStyler.createSecondaryLabel("No workouts found."));
        } else {
            for (Workout workout : workouts) {
                listContainer.add(createWorkoutCard(workout));
                listContainer.add(Box.createVerticalStrut(10));
            }
        }
        listContainer.revalidate();
        listContainer.repaint();
    }
    
    private JPanel createWorkoutCard(Workout workout) {
        ModernCard card = new ModernCard(new BorderLayout(10, 10));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel icon = new JLabel(createIcon("workout", 24, ThemeManager.getPrimary()));
        card.add(icon, BorderLayout.WEST);

        JPanel body = new JPanel(new GridLayout(0, 1, 4, 4));
        body.setOpaque(false);
        body.add(UIStyler.createBodyLabel(workout.getPlanName()));
        body.add(UIStyler.createSecondaryLabel(workout.getWorkoutType() + " • " + workout.getDurationMinutes() + " min"));
        card.add(body, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        actions.setOpaque(false);
        JButton edit = UIStyler.createSecondaryButton("Edit");
        edit.addActionListener(e -> openEditWorkoutDialog(workout));
        JButton delete = UIStyler.createDangerButton("Delete");
        delete.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(this, "Delete this workout?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.YES_OPTION) {
                workoutController.deleteWorkout(workout.getWorkoutId());
                refreshWorkouts();
            }
        });
        actions.add(edit);
        actions.add(delete);
        card.add(actions, BorderLayout.EAST);

        return card;
    }

    private JPanel createTodaysWorkoutCard() {
        ModernCard card = new ModernCard(new BorderLayout(12, 12));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = UIStyler.createSubtitleLabel("Today's Workout");
        title.setFont(ThemeManager.Fonts.BODY.deriveFont(Font.BOLD, 16f));
        card.add(title, BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(10, 10));
        body.setOpaque(false);

        JLabel image = new JLabel(createPlaceholderIcon("Workout", 220, 120));
        body.add(image, BorderLayout.WEST);

        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);

        info.add(UIStyler.createBodyLabel("Full Body Flow"));
        info.add(UIStyler.createSecondaryLabel("5 exercises • 18 min"));
        info.add(Box.createVerticalStrut(8));

        JButton start = UIStyler.createPrimaryButton("Start");
        start.addActionListener(e -> openWorkoutSessionDialog());
        info.add(start);

        body.add(info, BorderLayout.CENTER);
        card.add(body, BorderLayout.CENTER);
        return card;
    }
    
    private JPanel createCategorySelector() {
        JPanel selector = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        selector.setOpaque(false);

        for (String category : exerciseCategories) {
            JToggleButton btn = new JToggleButton(category);
            btn.setFont(ThemeManager.Fonts.BODY);
            btn.setFocusPainted(false);
            btn.setBackground(ThemeManager.getSurface());
            btn.setForeground(ThemeManager.getTextPrimary());
            btn.setBorder(BorderFactory.createLineBorder(ThemeManager.getBorder()));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setSelected(category.equals(selectedCategory));
            
            if (btn.isSelected()) {
                btn.setBackground(ThemeManager.getPrimary());
                btn.setForeground(Color.WHITE);
            }

            btn.addActionListener(e -> {
                selectedCategory = category;
                refreshExercises();
            });

            selector.add(btn);
        }

        return selector;
    }

    private void refreshExercises() {
        Component comp = findComponentByClientProperty(contentPanel, "exerciseList");
        if (comp instanceof JPanel) refreshExercises((JPanel) comp);
    }

    private void refreshExercises(JPanel listContainer) {
        listContainer.removeAll();
        List<Exercise> filtered = new ArrayList<>();
        for (Exercise ex : sampleExercises) {
            if (selectedCategory.equals("All") || ex.getCategory().equalsIgnoreCase(selectedCategory)) {
                filtered.add(ex);
            }
        }

        if (filtered.isEmpty()) {
            listContainer.add(UIStyler.createSecondaryLabel("No exercises found."));
        } else {
            for (Exercise ex : filtered) {
                listContainer.add(createExerciseCard(ex));
                listContainer.add(Box.createVerticalStrut(10));
            }
        }
        listContainer.revalidate();
        listContainer.repaint();
    }
    
    private JPanel createExerciseCard(Exercise exercise) {
        ModernCard card = new ModernCard(new BorderLayout(10, 10));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel thumb = new JLabel(createPlaceholderIcon(exercise.getName(), 104, 80));
        card.add(thumb, BorderLayout.WEST);

        JPanel body = new JPanel(new GridLayout(0, 1, 4, 4));
        body.setOpaque(false);
        body.add(UIStyler.createBodyLabel(exercise.getName()));
        body.add(UIStyler.createSecondaryLabel(exercise.getCategory() + " • " + exercise.getDurationSeconds() + "s"));

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        actions.setOpaque(false);

        JButton start = UIStyler.createPrimaryButton("Play");
        start.addActionListener(e -> openExerciseSessionDialog(exercise));
        actions.add(start);

        card.add(body, BorderLayout.CENTER);
        card.add(actions, BorderLayout.EAST);

        return card;
    }

    private void openWorkoutSessionDialog() {
        Exercise first = null;
        for (Exercise ex : sampleExercises) {
            if (selectedCategory.equals("All") || ex.getCategory().equalsIgnoreCase(selectedCategory)) {
                first = ex;
                break;
            }
        }
        if (first != null) openExerciseSessionDialog(first);
    }

    private void openExerciseSessionDialog(Exercise exercise) {
        JDialog dialog = new JDialog(this, exercise.getName(), true);
        dialog.setSize(450, 520);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(ThemeManager.getBackground());

        JLabel image = new JLabel(createPlaceholderIcon(exercise.getName(), 380, 180));
        panel.add(image, BorderLayout.NORTH);

        JPanel info = new JPanel(new BorderLayout(5, 5));
        info.setOpaque(false);
        info.add(UIStyler.createSubtitleLabel(exercise.getName()), BorderLayout.NORTH);
        info.add(UIStyler.createSecondaryLabel(exercise.getDescription()), BorderLayout.CENTER);
        panel.add(info, BorderLayout.CENTER);

        JPanel timerBox = new JPanel(new BorderLayout(5, 5));
        timerBox.setOpaque(false);

        JLabel timerLabel = UIStyler.createTitleLabel("00:00");
        timerBox.add(timerLabel, BorderLayout.CENTER);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        controls.setOpaque(false);
        JButton startBtn = UIStyler.createPrimaryButton("Start");
        JButton pauseBtn = UIStyler.createSecondaryButton("Pause");
        pauseBtn.setEnabled(false);

        controls.add(startBtn);
        controls.add(pauseBtn);
        timerBox.add(controls, BorderLayout.SOUTH);

        panel.add(timerBox, BorderLayout.SOUTH);

        final int[] secondsLeft = {exercise.getDurationSeconds()};
        Timer timer = new Timer(1000, null);
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (secondsLeft[0] <= 0) {
                    timer.stop();
                    startBtn.setEnabled(true);
                    pauseBtn.setEnabled(false);
                    timerLabel.setText("Done!");
                    return;
                }
                secondsLeft[0]--;
                int mins = secondsLeft[0] / 60;
                int secs = secondsLeft[0] % 60;
                timerLabel.setText(String.format("%02d:%02d", mins, secs));
            }
        });

        startBtn.addActionListener(e -> {
            timer.start();
            startBtn.setEnabled(false);
            pauseBtn.setEnabled(true);
        });

        pauseBtn.addActionListener(e -> {
            timer.stop();
            startBtn.setEnabled(true);
            pauseBtn.setEnabled(false);
        });

        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

    private ImageIcon createPlaceholderIcon(String text, int width, int height) {
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(ThemeManager.getPrimary());
        g.fillRoundRect(0, 0, width, height, 18, 18);
        g.setColor(ThemeManager.getTextPrimary());
        g.setFont(ThemeManager.Fonts.SUBTITLE);
        FontMetrics fm = g.getFontMetrics();
        String label = text.length() > 18 ? text.substring(0, 18) + "..." : text;
        int tw = fm.stringWidth(label);
        int th = fm.getAscent();
        g.drawString(label, (width - tw) / 2, (height + th) / 2 - 6);
        g.dispose();
        return new ImageIcon(img);
    }
    
    private void refreshDietPlans() {
        Component comp = findComponentByClientProperty(contentPanel, "dietList");
        if (comp instanceof JPanel) refreshDietPlans((JPanel) comp);
    }

    private void refreshDietPlans(JPanel listContainer) {
        listContainer.removeAll();
        List<DietPlan> diets = dietController.getUserDietPlans(currentUser.getUserId());

        if (diets.isEmpty()) {
            listContainer.add(UIStyler.createSecondaryLabel("No diet plans found."));
        } else {
            for (DietPlan diet : diets) {
                listContainer.add(createDietPlanCard(diet));
                listContainer.add(Box.createVerticalStrut(10));
            }
        }
        listContainer.revalidate();
        listContainer.repaint();
    }

    private JPanel createDietPlanCard(DietPlan plan) {
        ModernCard card = new ModernCard(new BorderLayout(10, 10));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel icon = new JLabel(createIcon("nutrition", 24, ThemeManager.getAccent()));
        card.add(icon, BorderLayout.WEST);

        JPanel body = new JPanel(new GridLayout(0, 1, 4, 4));
        body.setOpaque(false);
        body.add(UIStyler.createBodyLabel(plan.getPlanName()));
        body.add(UIStyler.createSecondaryLabel(plan.getDietType() + " • " + plan.getDailyCalorieTarget() + " kcal"));

        JPanel macro = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        macro.setOpaque(false);
        macro.add(UIStyler.createSecondaryLabel("P: " + (int) plan.getDailyProteinG() + "g"));
        macro.add(UIStyler.createSecondaryLabel("C: " + (int) plan.getDailyCarbsG() + "g"));
        macro.add(UIStyler.createSecondaryLabel("F: " + (int) plan.getDailyFatsG() + "g"));
        body.add(macro);

        card.add(body, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        actions.setOpaque(false);

        JButton edit = UIStyler.createSecondaryButton("Edit");
        edit.addActionListener(e -> openEditDietDialog(plan));
        JButton delete = UIStyler.createDangerButton("Delete");
        delete.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(this, "Delete this diet plan?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.YES_OPTION) {
                dietController.deleteDietPlan(plan.getPlanId());
                refreshDietPlans();
            }
        });

        actions.add(edit);
        actions.add(delete);
        card.add(actions, BorderLayout.EAST);

        return card;
    }

    private void refreshProgress() {
        Component comp = findComponentByClientProperty(contentPanel, "progressTable");
        if (!(comp instanceof JTable)) return;

        JTable table = (JTable) comp;
        List<Progress> progressList = progressController.getAllProgress(currentUser.getUserId());
        Object[][] data = new Object[progressList.size()][5];

        for (int i = 0; i < progressList.size(); i++) {
            Progress p = progressList.get(i);
            data[i][0] = p.getProgressDate().toString();
            data[i][1] = String.format("%.1f kg", p.getWeightKg());
            data[i][2] = p.getCaloriesConsumed();
            data[i][3] = p.getWaterIntakeActualMl();
            data[i][4] = String.format("%.1f h", p.getSleepHours());
        }

        table.setModel(new javax.swing.table.DefaultTableModel(data, new String[]{"Date", "Weight", "Calories", "Water (ml)", "Sleep"}));
        table.setEnabled(false);
    }

    private Component findComponentByClientProperty(Component root, String key) {
        if (root instanceof JComponent) {
            Object prop = ((JComponent) root).getClientProperty(key);
            if (prop != null) return (Component) prop;
        }
        if (root instanceof Container) {
            for (Component child : ((Container) root).getComponents()) {
                Component found = findComponentByClientProperty(child, key);
                if (found != null) return found;
            }
        }
        return null;
    }

    // --- Dialog Methods (Logic unchanged, just visual polish) ---

    private void openAddWorkoutDialog() {
        JDialog dialog = new JDialog(this, "Add Workout", true);
        dialog.setSize(450, 500);
        dialog.setLocationRelativeTo(this);
        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JTextField nameField = new JTextField();
        JComboBox<String> typeBox = new JComboBox<>(Constants.WORKOUT_TYPES);
        JComboBox<String> difficultyBox = new JComboBox<>(Constants.DIFFICULTY_LEVELS);
        JSpinner durationSpinner = new JSpinner(new SpinnerNumberModel(30, 5, 300, 5));
        JSpinner frequencySpinner = new JSpinner(new SpinnerNumberModel(3, 1, 7, 1));
        panel.add(UIStyler.createSecondaryLabel("Plan Name")); panel.add(nameField);
        panel.add(UIStyler.createSecondaryLabel("Type")); panel.add(typeBox);
        panel.add(UIStyler.createSecondaryLabel("Difficulty")); panel.add(difficultyBox);
        panel.add(UIStyler.createSecondaryLabel("Duration (min)")); panel.add(durationSpinner);
        panel.add(UIStyler.createSecondaryLabel("Frequency (per week)")); panel.add(frequencySpinner);
        JButton saveBtn = UIStyler.createPrimaryButton("Create");
        saveBtn.addActionListener(e -> {
            String msg = workoutController.createWorkout(currentUser.getUserId(), nameField.getText(), (String) typeBox.getSelectedItem(), (String) difficultyBox.getSelectedItem(), (int) durationSpinner.getValue(), (int) frequencySpinner.getValue());
            JOptionPane.showMessageDialog(dialog, msg);
            if (msg.toLowerCase().contains("success")) { dialog.dispose(); refreshWorkouts(); }
        });
        panel.add(saveBtn);
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

    private void openAddExerciseDialog() {
        JDialog dialog = new JDialog(this, "Add Exercise", true);
        dialog.setSize(450, 520);
        dialog.setLocationRelativeTo(this);
        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JTextField nameField = new JTextField();
        JTextField descField = new JTextField();
        JComboBox<String> categoryBox = new JComboBox<>(exerciseCategories);
        JComboBox<String> difficultyBox = new JComboBox<>(Constants.DIFFICULTY_LEVELS);
        JSpinner durationSpinner = new JSpinner(new SpinnerNumberModel(60, 10, 600, 10));
        panel.add(UIStyler.createSecondaryLabel("Name")); panel.add(nameField);
        panel.add(UIStyler.createSecondaryLabel("Description")); panel.add(descField);
        panel.add(UIStyler.createSecondaryLabel("Category")); panel.add(categoryBox);
        panel.add(UIStyler.createSecondaryLabel("Difficulty")); panel.add(difficultyBox);
        panel.add(UIStyler.createSecondaryLabel("Duration (seconds)")); panel.add(durationSpinner);
        JButton saveBtn = UIStyler.createPrimaryButton("Save");
        saveBtn.addActionListener(e -> {
            Exercise ex = createExercise(nameField.getText(), descField.getText(), (String) categoryBox.getSelectedItem(), (String) difficultyBox.getSelectedItem(), "", "", (int) durationSpinner.getValue());
            sampleExercises.add(ex);
            refreshExercises();
            dialog.dispose();
        });
        panel.add(saveBtn);
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

    private void openEditWorkoutDialog(Workout workout) {
        if (workout == null) return;
        JDialog dialog = new JDialog(this, "Edit Workout", true);
        dialog.setSize(450, 520);
        dialog.setLocationRelativeTo(this);
        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JTextField nameField = new JTextField(workout.getPlanName());
        JComboBox<String> typeBox = new JComboBox<>(Constants.WORKOUT_TYPES);
        typeBox.setSelectedItem(workout.getWorkoutType());
        JComboBox<String> difficultyBox = new JComboBox<>(Constants.DIFFICULTY_LEVELS);
        difficultyBox.setSelectedItem(workout.getDifficultyLevel());
        JSpinner durationSpinner = new JSpinner(new SpinnerNumberModel(workout.getDurationMinutes(), 5, 300, 5));
        JSpinner frequencySpinner = new JSpinner(new SpinnerNumberModel(workout.getFrequencyPerWeek(), 1, 7, 1));
        panel.add(UIStyler.createSecondaryLabel("Plan Name")); panel.add(nameField);
        panel.add(UIStyler.createSecondaryLabel("Type")); panel.add(typeBox);
        panel.add(UIStyler.createSecondaryLabel("Difficulty")); panel.add(difficultyBox);
        panel.add(UIStyler.createSecondaryLabel("Duration (min)")); panel.add(durationSpinner);
        panel.add(UIStyler.createSecondaryLabel("Frequency (per week)")); panel.add(frequencySpinner);
        JButton saveBtn = UIStyler.createPrimaryButton("Update");
        saveBtn.addActionListener(e -> {
            workout.setPlanName(nameField.getText());
            workout.setWorkoutType((String) typeBox.getSelectedItem());
            workout.setDifficultyLevel((String) difficultyBox.getSelectedItem());
            workout.setDurationMinutes((int) durationSpinner.getValue());
            workout.setFrequencyPerWeek((int) frequencySpinner.getValue());
            String msg = workoutController.updateWorkout(workout);
            JOptionPane.showMessageDialog(dialog, msg);
            if (msg.toLowerCase().contains("success")) { dialog.dispose(); refreshWorkouts(); }
        });
        panel.add(saveBtn);
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

    private void openAddDietDialog() {
        JDialog dialog = new JDialog(this, "Add Diet Plan", true);
        dialog.setSize(450, 600);
        dialog.setLocationRelativeTo(this);
        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JTextField nameField = new JTextField();
        JComboBox<String> dietType = new JComboBox<>(Constants.DIET_TYPES);
        JSpinner calories = new JSpinner(new SpinnerNumberModel(2000, 500, 5000, 100));
        JSpinner protein = new JSpinner(new SpinnerNumberModel(100.0, 0.0, 500.0, 1.0));
        JSpinner carbs = new JSpinner(new SpinnerNumberModel(200.0, 0.0, 500.0, 1.0));
        JSpinner fats = new JSpinner(new SpinnerNumberModel(70.0, 0.0, 300.0, 1.0));
        panel.add(UIStyler.createSecondaryLabel("Plan Name")); panel.add(nameField);
        panel.add(UIStyler.createSecondaryLabel("Diet Type")); panel.add(dietType);
        panel.add(UIStyler.createSecondaryLabel("Daily Calories")); panel.add(calories);
        panel.add(UIStyler.createSecondaryLabel("Protein (g)")); panel.add(protein);
        panel.add(UIStyler.createSecondaryLabel("Carbs (g)")); panel.add(carbs);
        panel.add(UIStyler.createSecondaryLabel("Fats (g)")); panel.add(fats);
        JButton saveBtn = UIStyler.createPrimaryButton("Create");
        saveBtn.addActionListener(e -> {
            String msg = dietController.createDietPlan(currentUser.getUserId(), nameField.getText(), (String) dietType.getSelectedItem(), (int) calories.getValue(), (double) protein.getValue(), (double) carbs.getValue(), (double) fats.getValue());
            JOptionPane.showMessageDialog(dialog, msg);
            if (msg.toLowerCase().contains("success")) { dialog.dispose(); refreshDietPlans(); }
        });
        panel.add(saveBtn);
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

    private void openEditDietDialog(DietPlan plan) {
        if (plan == null) return;
        JDialog dialog = new JDialog(this, "Edit Diet Plan", true);
        dialog.setSize(450, 600);
        dialog.setLocationRelativeTo(this);
        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JTextField nameField = new JTextField(plan.getPlanName());
        JComboBox<String> dietType = new JComboBox<>(Constants.DIET_TYPES);
        dietType.setSelectedItem(plan.getDietType());
        JSpinner calories = new JSpinner(new SpinnerNumberModel(plan.getDailyCalorieTarget(), 500, 5000, 100));
        JSpinner protein = new JSpinner(new SpinnerNumberModel(plan.getDailyProteinG(), 0.0, 500.0, 1.0));
        JSpinner carbs = new JSpinner(new SpinnerNumberModel(plan.getDailyCarbsG(), 0.0, 500.0, 1.0));
        JSpinner fats = new JSpinner(new SpinnerNumberModel(plan.getDailyFatsG(), 0.0, 300.0, 1.0));
        panel.add(UIStyler.createSecondaryLabel("Plan Name")); panel.add(nameField);
        panel.add(UIStyler.createSecondaryLabel("Diet Type")); panel.add(dietType);
        panel.add(UIStyler.createSecondaryLabel("Daily Calories")); panel.add(calories);
        panel.add(UIStyler.createSecondaryLabel("Protein (g)")); panel.add(protein);
        panel.add(UIStyler.createSecondaryLabel("Carbs (g)")); panel.add(carbs);
        panel.add(UIStyler.createSecondaryLabel("Fats (g)")); panel.add(fats);
        JButton saveBtn = UIStyler.createPrimaryButton("Update");
        saveBtn.addActionListener(e -> {
            plan.setPlanName(nameField.getText());
            plan.setDietType((String) dietType.getSelectedItem());
            plan.setDailyCalorieTarget((int) calories.getValue());
            plan.setDailyProteinG((double) protein.getValue());
            plan.setDailyCarbsG((double) carbs.getValue());
            plan.setDailyFatsG((double) fats.getValue());
            String msg = dietController.updateDietPlan(plan);
            JOptionPane.showMessageDialog(dialog, msg);
            if (msg.toLowerCase().contains("success")) { dialog.dispose(); refreshDietPlans(); }
        });
        panel.add(saveBtn);
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

    private void openLogProgressDialog() {
        JDialog dialog = new JDialog(this, "Log Progress", true);
        dialog.setSize(450, 520);
        dialog.setLocationRelativeTo(this);
        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JSpinner weightSpinner = new JSpinner(new SpinnerNumberModel(currentUser.getCurrentWeightKg(), 20.0, 300.0, 0.1));
        JSpinner caloriesSpinner = new JSpinner(new SpinnerNumberModel(2000, 500, 5000, 100));
        JSpinner waterSpinner = new JSpinner(new SpinnerNumberModel(2000, 0, 10000, 100));
        JSpinner sleepSpinner = new JSpinner(new SpinnerNumberModel(8.0, 0.0, 24.0, 0.5));
        JTextField moodField = new JTextField();
        panel.add(UIStyler.createSecondaryLabel("Weight (kg)")); panel.add(weightSpinner);
        panel.add(UIStyler.createSecondaryLabel("Calories Consumed")); panel.add(caloriesSpinner);
        panel.add(UIStyler.createSecondaryLabel("Water Intake (ml)")); panel.add(waterSpinner);
        panel.add(UIStyler.createSecondaryLabel("Sleep Hours")); panel.add(sleepSpinner);
        panel.add(UIStyler.createSecondaryLabel("Mood")); panel.add(moodField);
        JButton saveBtn = UIStyler.createPrimaryButton("Save Progress");
        saveBtn.addActionListener(e -> {
            String msg = progressController.logProgress(currentUser.getUserId(), (double) weightSpinner.getValue(), (Integer) caloriesSpinner.getValue(), 0, (Integer) waterSpinner.getValue(), (double) sleepSpinner.getValue(), moodField.getText());
            JOptionPane.showMessageDialog(dialog, msg);
            if (msg.toLowerCase().contains("success")) { dialog.dispose(); refreshProgress(); }
        });
        panel.add(saveBtn);
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

    // --- Inner Classes for UI Effects ---

    /**
     * A JPanel with a rounded rectangle background, shadow, and hover animation.
     */
    class ModernCard extends JPanel {
        private boolean isHovered = false;

        public ModernCard() {
            this(new BorderLayout());
        }

        public ModernCard(LayoutManager layout) {
            super(layout);
            setOpaque(false);
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    isHovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    isHovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();

            // Shadow
            if (isHovered) {
                g2.setColor(new Color(0, 0, 0, 40));
                g2.fillRoundRect(4, 4, width - 1, height - 1, 15, 15);
            } else {
                g2.setColor(new Color(0, 0, 0, 15));
                g2.fillRoundRect(2, 2, width - 1, height - 1, 12, 12);
            }

            // Background (Glassmorphism)
            Color bg = ThemeManager.getSurface();
            g2.setColor(new Color(bg.getRed(), bg.getGreen(), bg.getBlue(), 240));
            g2.fillRoundRect(0, 0, width - 1, height - 1, 12, 12);

            // Border
            g2.setColor(ThemeManager.getBorder());
            g2.setStroke(new BasicStroke(0.5f));
            g2.drawRoundRect(0, 0, width - 1, height - 1, 12, 12);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * Background panel with animated floating particles and gradient.
     */
    class AnimatedBackgroundPanel extends JPanel {
        private final List<Point> particles = new ArrayList<>();
        private final List<Color> particleColors = new ArrayList<>();
        private final Timer animationTimer;
        private int gradientOffset = 0;

        public AnimatedBackgroundPanel() {
            setLayout(new BorderLayout());
            
            // Initialize particles
            for (int i = 0; i < 30; i++) {
                int x = (int) (Math.random() * 1400);
                int y = (int) (Math.random() * 900);
                particles.add(new Point(x, y));
                particleColors.add(new Color(
                        ThemeManager.getPrimary().getRed(),
                        ThemeManager.getPrimary().getGreen(),
                        ThemeManager.getPrimary().getBlue(),
                        (int) (Math.random() * 50 + 10)
                ));
            }

            // Animation loop (approx 60fps)
            animationTimer = new Timer(16, e -> {
                updateParticles();
                gradientOffset++;
                if (gradientOffset > 1000) gradientOffset = 0;
                repaint();
            });
        }

        public void startAnimation() {
            animationTimer.start();
        }

        public void stopAnimation() {
            animationTimer.stop();
        }

        private void updateParticles() {
            for (Point p : particles) {
                p.x += (Math.random() * 2 - 1); // Drift X
                p.y -= (Math.random() * 1 + 0.5); // Float Up

                // Reset if off screen
                if (p.y < -10) {
                    p.y = getHeight() + 10;
                    p.x = (int) (Math.random() * getWidth());
                }
                if (p.x < -10) p.x = getWidth() + 10;
                if (p.x > getWidth() + 10) p.x = -10;
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            // 1. Base Gradient
            Color c1 = ThemeManager.getBackground();
            Color c2 = ThemeManager.isDarkMode() ? new Color(20, 20, 35) : new Color(230, 235, 245);
            GradientPaint gp = new GradientPaint(0, 0, c1, w, h, c2);
            g2.setPaint(gp);
            g2.fillRect(0, 0, w, h);

            // 2. Animated Mesh/Blobs
            for (int i = 0; i < particles.size(); i++) {
                Point p = particles.get(i);
                Color color = particleColors.get(i);
                
                // Draw blob
                int size = 20 + (i % 5) * 10;
                g2.setColor(color);
                g2.fillOval(p.x, p.y, size, size);
            }

            // 3. Subtle Global Light Refraction (Simulated)
            Point2D center = new Point2D.Float(w / 2f + (float)Math.sin(gradientOffset * 0.01) * 200, h / 2f);
            float[] dist = {0.0f, 0.5f, 1.0f};
            Color[] colors = {
                    new Color(255, 255, 255, ThemeManager.isDarkMode() ? 5 : 15),
                    new Color(255, 255, 255, 0),
                    new Color(255, 255, 255, 0)
            };
            RadialGradientPaint rgp = new RadialGradientPaint(center, w * 0.6f, dist, colors);
            g2.setPaint(rgp);
            g2.fillRect(0, 0, w, h);

            g2.dispose();
        }
    }
}