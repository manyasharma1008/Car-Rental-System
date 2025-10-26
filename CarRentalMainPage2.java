import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.*;
import javax.swing.*;
import javax.swing.Timer;
import javax.swing.border.*;

// Simple user object
class User {
    String name;
    String email;
    User(String name, String email) { this.name = name; this.email = email; }
    User(String name) { this(name, ""); }
    @Override
    public String toString() { return name; }
}

public class CarRentalMainPage2 extends JFrame {

    private final JScrollPane scrollPane;
    private final JPanel contentWrapper;
    private final Color pageOffWhite = new Color(250, 250, 247);
    private final java.util.List<Component> anchors = new ArrayList<>();
    private User currentUser = null; // tracks logged-in user
    private final int MAX_CONTENT_WIDTH = 980; // ** ALIGNMENT CONSTANT **

    class LoginDialog extends JDialog {
    private JTextField nameField, emailField;
    private User loggedInUser = null;

    LoginDialog(JFrame parent) {
        super(parent, "Login / Signup", true);
        setLayout(new BorderLayout());
        setSize(320, 200);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(Box.createVerticalStrut(10));
        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);

        panel.add(Box.createVerticalStrut(15));
        JButton loginBtn = new JButton("Login / Signup");
    loginBtn.addActionListener(_e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            if (name.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter name and email.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            loggedInUser = new User(name, email);
            dispose(); // close dialog
        });
        panel.add(loginBtn);

        add(panel, BorderLayout.CENTER);
    }

    User getLoggedInUser() {
        return loggedInUser;
    }
}

    public CarRentalMainPage2() {
        setTitle("Car Rental Services");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Use layered pane: background animation + content on top
        JLayeredPane layered = new JLayeredPane();
        layered.setPreferredSize(new Dimension(1200, 900));
        add(layered, BorderLayout.CENTER);

        AnimatedBackgroundPanel bg = new AnimatedBackgroundPanel();
        bg.setBounds(0, 0, 1200, 820);
        layered.add(bg, Integer.valueOf(0));

        // Top bar (title left, login right)
        JPanel topBarContainer = createTopBar();
        topBarContainer.setBounds(0, 0, 1200, 72);
        layered.add(topBarContainer, Integer.valueOf(2));

        // ** ALIGNMENT FIX: Remove redundant fullContent and use a wrapper for centering **

        // content wrapper with controlled max width
        contentWrapper = new JPanel();
        contentWrapper.setOpaque(false);
        contentWrapper.setLayout(new BoxLayout(contentWrapper, BoxLayout.Y_AXIS));
        contentWrapper.setBorder(BorderFactory.createEmptyBorder(22, 0, 30, 0)); // Reduced side padding
        
        // This size will be used by the scroll pane viewport to set the preferred width
        contentWrapper.setPreferredSize(new Dimension(MAX_CONTENT_WIDTH, 1500)); 
        contentWrapper.setMaximumSize(new Dimension(MAX_CONTENT_WIDTH, 1500)); // Crucial for BoxLayout

        // Add sections to wrapper (nav, hero, car type, rti, why us, faq, reviews)
        // ** ALIGNMENT FIX: Nav Row uses FlowLayout(CENTER) within the BoxLayout column
        contentWrapper.add(createNavRow()); // navigation row
        contentWrapper.add(Box.createVerticalStrut(12)); 

        // All sections are added to wrapper. They are now horizontally centered 
        // because the section wrapper uses FlowLayout.CENTER (in createAndAddSection)
        // and the contentWrapper's max size forces it into a narrow column.
        anchors.add(createAndAddSection(contentWrapper, createHeroSection())); // 0
        contentWrapper.add(Box.createVerticalStrut(12));
        anchors.add(createAndAddSection(contentWrapper, createCarTypeSection())); // 1
        contentWrapper.add(Box.createVerticalStrut(12));
        anchors.add(createAndAddSection(contentWrapper, createRTISection())); // 2
        contentWrapper.add(Box.createVerticalStrut(24));
        anchors.add(createAndAddSection(contentWrapper, createWhyUsSection())); // 3
        contentWrapper.add(Box.createVerticalStrut(24));
        anchors.add(createAndAddSection(contentWrapper, createFAQSection())); // 4
        contentWrapper.add(Box.createVerticalStrut(24));
        anchors.add(createAndAddSection(contentWrapper, createReviewsSection())); // 5

        // Wrap with scroll pane
        JScrollPane sp = new JScrollPane(contentWrapper, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sp.getVerticalScrollBar().setUnitIncrement(18);
        sp.setOpaque(false);
        sp.getViewport().setOpaque(false);
        sp.setBorder(null);

        // ** ALIGNMENT FIX: Use MAX_CONTENT_WIDTH for the scrollable area **
        sp.setBounds((1200 - MAX_CONTENT_WIDTH) / 2, topBarContainer.getHeight(), MAX_CONTENT_WIDTH, 820 - topBarContainer.getHeight());
        layered.add(sp, Integer.valueOf(4));
        this.scrollPane = sp;

        // keep layered sizes updated on resize
        addComponentListener(new ComponentAdapter() {
            @Override public void componentResized(ComponentEvent e) {
                Dimension s = getContentPane().getSize();
                layered.setPreferredSize(s);
                bg.setSize(s);
                topBarContainer.setSize(s.width, topBarContainer.getHeight());
                
                // ** ALIGNMENT FIX: Dynamic centering of the JScrollPane based on current frame size **
                int center_x = (s.width - MAX_CONTENT_WIDTH) / 2;
                int scroll_width = Math.min(MAX_CONTENT_WIDTH, s.width);
                sp.setBounds(center_x, topBarContainer.getHeight(), scroll_width, s.height - topBarContainer.getHeight());
            }
        });

        setVisible(true);
    }

    // Top bar: left title, right login
    private JPanel createTopBar() {
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(true);
        top.setBackground(new Color(255, 255, 255, 230));
        top.setBorder(new CompoundBorder(new MatteBorder(0,0,1,0,new Color(230,230,230)),
                new EmptyBorder(10, 22, 10, 22)));

        // left title
        JLabel title = new JLabel("Car Rental Services");
        title.setFont(new Font("Dialog", Font.BOLD, 20));
        title.setForeground(Color.BLACK);
        top.add(title, BorderLayout.WEST);

        // right login/signup
        JButton login = new JButton("Login / Signup");
        styleTopButton(login);
    login.addActionListener(_e -> {
            LoginDialog dialog = new LoginDialog(CarRentalMainPage2.this);
            dialog.setVisible(true);
            if (dialog.getLoggedInUser() != null) {
                currentUser = dialog.getLoggedInUser();
                login.setText("Hi, " + currentUser.name);
            }
        });

        // add login button to the right side and return
        top.add(login, BorderLayout.EAST);
        return top;
    }

    // Navigation row (Center-aligned already)
    // ** ALIGNMENT FIX: The use of FlowLayout.CENTER here is correct and essential. **
    private JPanel createNavRow() {
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 6));
        nav.setOpaque(false);
        String[] items = new String[] {"Features", "Choose Car Type", "Ratings", "Why Us", "FAQs", "Reviews"};
        for (int i = 0; i < items.length; i++) {
            final int idx = i;
            JButton b = new JButton(items[i]);
            b.setBorder(new EmptyBorder(7, 10, 7, 10));
            b.setFocusPainted(false);
            b.setBackground(new Color(245,245,246));
            b.setFont(new Font("Dialog", Font.PLAIN, 13));
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            b.addActionListener(_e -> scrollToAnchor(idx));
            b.addMouseListener(new HoverAdapter(b));
            b.setForeground(Color.BLACK); // ensure black text
            nav.add(b);
        }
        // ** ALIGNMENT FIX: Ensure this nav panel can be centered by its parent **
        nav.setAlignmentX(Component.CENTER_ALIGNMENT); 
        return nav;
    }

    /**
     * Helper to wrap section content in a card. This is what aligns the cards.
     */
    private Component createAndAddSection(JPanel wrapper, JComponent comp) {
        RoundedPanel card = new RoundedPanel(12, new Color(255,255,255, 245));
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(14, 14, 14, 14));
        card.add(comp, BorderLayout.CENTER);
        card.setMaximumSize(new Dimension(920, Integer.MAX_VALUE));
        
        // This outer panel ensures the card is CENTER-aligned due to BoxLayout on wrapper
        // The fact that the card's max width is less than the wrapper's width is key.
        JPanel outer = new JPanel(new FlowLayout(FlowLayout.CENTER)); 
        outer.setOpaque(false);
        outer.add(card); // The card will be centered within the flow layout
        
        // ** ALIGNMENT FIX: Essential to center the card wrapper in the BoxLayout **
        outer.setAlignmentX(Component.CENTER_ALIGNMENT); 
        wrapper.add(outer);
        return outer;
    }

    // Hero section (left text, right image tablet). 
private JComponent createHeroSection() {
    // Main panel for the hero section, using BorderLayout
    JPanel p = new JPanel(new BorderLayout(14, 0));
    p.setOpaque(false);

    // Left text and button (BorderLayout.CENTER)
    JPanel left = new JPanel();
    left.setOpaque(false);
    left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
    
    // Content alignment set to left for clean presentation
    JLabel h = new JLabel("<html><span style='font-size:18px'>Rent a car in minutes — </span>" + "<span style='font-size:22px'><b>Simple • Flexible • Transparent</b></span></html>");
    h.setFont(new Font("Dialog", Font.PLAIN, 18));
    h.setFont(new Font("Dialog", Font.PLAIN, 18));
    h.setForeground(Color.BLACK);
    h.setAlignmentX(Component.LEFT_ALIGNMENT);
    left.add(h);

    JLabel sub = new JLabel("Wide fleet across cities • Doorstep delivery • With or Without Driver options");
    sub.setFont(new Font("Dialog", Font.PLAIN, 13));
    sub.setForeground(new Color(30, 30, 30));
    sub.setAlignmentX(Component.LEFT_ALIGNMENT);
    left.add(Box.createVerticalStrut(6)); // small gap
    left.add(sub);

    // ** FIX 1: Add the "Explore Cars" button **
    JPanel ct = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
    ct.setOpaque(false);
    JButton explore = new JButton("Explore Cars");
    stylePrimaryButton(explore); // This button style makes it black/dark
    ct.add(explore);
    left.add(Box.createVerticalStrut(8));
    left.add(ct); // Add the button container
    left.setPreferredSize(new Dimension(450, 200)); // Set a reasonable preferred width
    left.setMaximumSize(left.getPreferredSize());

    p.add(left, BorderLayout.CENTER);

    // Right image panel - Service Highlights card
    RoundedPanel right = new RoundedPanel(12, new Color(245, 252, 255, 240));
    
    // ** FIX 2: Reduced preferred width to 240 (from ~300) to shift it left 
    // and match the image layout **
    right.setPreferredSize(new Dimension(240, 220)); 
    right.setLayout(new BorderLayout(0,6));
    right.setBorder(new EmptyBorder(12,12,12,12));

    JLabel cardTitle = new JLabel("Service Highlights");
    cardTitle.setFont(new Font("Dialog", Font.BOLD, 16));
    cardTitle.setForeground(new Color(10,10,10));
    right.add(cardTitle, BorderLayout.NORTH);

    // Image size adjusted for the 240px wide card
    JLabel image = loadImageLabel("images/herocar.jpeg", 220, 160, "🚗"); 
    image.setHorizontalAlignment(SwingConstants.CENTER);
    right.add(image, BorderLayout.CENTER);

    JPanel bullets = new JPanel(new GridLayout(0,1,2,2));
    bullets.setOpaque(false);
    bullets.add(makeBullet("Transparent pricing"));
    bullets.add(makeBullet("Well maintained vehicles"));
    right.add(bullets, BorderLayout.SOUTH);
    
    // ** FIX 3: Wrapper to reduce the gap between text and card (i.e., push the card left) **
    // The previous wrapper solution was slightly over-engineered.
    // By reducing the preferred width of 'right' to 240 (above) and keeping 
    // the BorderLayout(14, 0) gap, the layout is naturally tighter.
    // We can simply add 'right' to the EAST with a smaller gap to match the visual.

    JPanel rightWrapper = new JPanel(new BorderLayout(5, 0));
    rightWrapper.setOpaque(false);
    
    // Place the small right panel in the WEST of the wrapper
    rightWrapper.add(right, BorderLayout.WEST); 
    
    // Add a small spacer to the EAST of the wrapper to define its max extent, 
    // this ensures the card moves left relative to the full card width.
    rightWrapper.add(Box.createHorizontalStrut(10), BorderLayout.EAST); 

    p.add(rightWrapper, BorderLayout.EAST);
    return p;
}

    // Car tablet with image and button for driver options
    private JComponent createCarTablet(String label, String subtitle, String imagePath) {
        Color baby = new Color(220,238,255);
        RoundedPanel panel = new RoundedPanel(12, baby);
        panel.setPreferredSize(new Dimension(300, 265));
        panel.setLayout(new BorderLayout());
        panel.setBorder(new EmptyBorder(10,10,10,10));

        // top area with image
        JLabel img = loadImageLabel(imagePath, 260, 140, "🚘");
        img.setBorder(new EmptyBorder(0,0,8,0));
        panel.add(img, BorderLayout.NORTH);
        
        //centre title and subtitle
        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        
        JLabel name = new JLabel(label);
        name.setFont(new Font("Dialog", Font.BOLD, 16));
        name.setForeground(Color.BLACK);
        name.setAlignmentX(Component.CENTER_ALIGNMENT); // center text horizontally
        
        JLabel sub = new JLabel(subtitle);
        sub.setFont(new Font("Dialog", Font.PLAIN, 12));
        sub.setForeground(new Color(30,30,30));
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);
        textPanel.add(name);
        textPanel.add(Box.createVerticalStrut(4)); // spacing between title and subtitle
        textPanel.add(sub);
        panel.add(textPanel, BorderLayout.CENTER);

        // bottom: choose options button (Center-aligned)
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER)); 
        bottom.setOpaque(false);
        JButton choose = new JButton("Choose Options");
        styleSmallPrimary(choose); // Now black
        bottom.add(choose);
        panel.add(bottom, BorderLayout.SOUTH);

        // hover effect
        panel.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { panel.setBackground(new Color(205,235,255)); }
            @Override public void mouseExited(MouseEvent e) { panel.setBackground(baby); }
        });

        // popup menu for With / Without driver
        JPopupMenu menu = new JPopupMenu();
        JMenuItem withDrive = new JMenuItem("With Driver");
        JMenuItem withoutDrive = new JMenuItem("Without Driver");
        withDrive.addActionListener(_ae -> {
            if (currentUser == null) {
                // Force login
                LoginDialog dialog = new LoginDialog(CarRentalMainPage2.this);
                dialog.setVisible(true);
                if (dialog.getLoggedInUser() != null) {
                    currentUser = dialog.getLoggedInUser();
                } else {
                    return; // cancel booking if user didn't log in
                }
            }
            // Ask booking details
            String peopleStr = JOptionPane.showInputDialog(this, "Number of people for the ride?");
            String date = JOptionPane.showInputDialog(this, "Booking Date (dd-mm-yyyy)?");
            String time = JOptionPane.showInputDialog(this, "Booking Time (HH:mm)?");
            JOptionPane.showMessageDialog(panel,
            currentUser.name + " booked " + label + " with driver for " + peopleStr + " people on " + date + " at " + time, "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
        });
        
        withoutDrive.addActionListener(_ae -> {
            if (currentUser == null) {
                // Force login
                LoginDialog dialog = new LoginDialog(CarRentalMainPage2.this);
                dialog.setVisible(true);
                if (dialog.getLoggedInUser() != null) {
                    currentUser = dialog.getLoggedInUser();
                } else {
                    return; // cancel booking if user didn't log in
                }
            }
            // Ask booking details
            String peopleStr = JOptionPane.showInputDialog(this, "Number of people for the ride?");
            String date = JOptionPane.showInputDialog(this, "Booking Date (dd-mm-yyyy)?");
            String time = JOptionPane.showInputDialog(this, "Booking Time (HH:mm)?");
            JOptionPane.showMessageDialog(panel, currentUser.name + " booked " + label + " without driver for " + peopleStr + " people on " + date + " at " + time, "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
        });

        menu.add(withDrive);
        menu.add(withoutDrive);
        choose.addActionListener(_e -> {
            menu.show(choose, 0, choose.getHeight());
        });

        return panel;
    }

    // Ratings & Stats (RTI) (Center-aligned by the section wrapper)
    private JComponent createRTISection() {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        JLabel title = new JLabel("Ratings & Stats");
        title.setFont(new Font("Dialog", Font.BOLD, 18));
        title.setForeground(Color.BLACK);
        p.add(title, BorderLayout.NORTH);

        JPanel mid = new JPanel(new GridLayout(1, 2, 12, 12));
        mid.setOpaque(false);
        mid.setBorder(new EmptyBorder(10,0,0,0));

        RoundedPanel left = new RoundedPanel(10, new Color(255,255,255, 245));
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(new EmptyBorder(12,12,12,12));
        JLabel overall = new JLabel("Overall Rating");
        overall.setFont(new Font("Dialog", Font.BOLD, 14));
        overall.setForeground(Color.BLACK);
        overall.setAlignmentX(Component.CENTER_ALIGNMENT); // Center alignment
        left.add(overall);
        left.add(Box.createVerticalStrut(8));
        JProgressBar pb = new JProgressBar(0,100);
        pb.setValue(86);
        pb.setStringPainted(true);
        pb.setString("4.3 / 5");
        pb.setAlignmentX(Component.CENTER_ALIGNMENT); // Center alignment
        left.add(pb);
        left.add(Box.createVerticalStrut(10));
        JLabel most = new JLabel("Most Rented Car: Hyundai i20");
        most.setFont(new Font("Dialog", Font.BOLD, 13));
        most.setForeground(new Color(0,86,210));
        most.setAlignmentX(Component.CENTER_ALIGNMENT); // Center alignment
        left.add(most);

        RoundedPanel right = new RoundedPanel(10, new Color(255,255,255, 245));
        right.setLayout(new GridLayout(2, 2, 8, 8));
        right.setBorder(new EmptyBorder(12,12,12,12));
        right.add(makeStatPanel("Total Bookings", "12,430"));
        right.add(makeStatPanel("Active Cities", "48"));
        right.add(makeStatPanel("Avg Trip (km)", "36"));
        right.add(makeStatPanel("Fleet Size", "1,920"));

        mid.add(left);
        mid.add(right);
        p.add(mid, BorderLayout.CENTER);
        return p;
    }

    // Car type section: fixed GridLayout to ensure all three visible
    private JComponent createCarTypeSection() {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        
        JLabel title = new JLabel("Choose the type of Car");
        title.setFont(new Font("Dialog", Font.BOLD, 18));
        title.setForeground(Color.BLACK);
        title.setAlignmentX(Component.CENTER_ALIGNMENT); // Center alignment
        p.add(title);
        p.add(Box.createVerticalStrut(8));

        JPanel grid = new JPanel(new GridLayout(1, 3, 12, 0)); // ensures 3 equal columns
        grid.setOpaque(false);

        grid.add(createCarTablet("Hatchback", "Efficient & compact", "images/hatchback.jpeg"));
        grid.add(createCarTablet("Sedan", "Comfort & style", "images/sedan.jpeg"));
        grid.add(createCarTablet("SUV", "Spacious & powerful", "images/suv.jpeg"));

        p.add(grid);
        return p;
    }

    private JPanel makeStatPanel(String label, String value) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        JLabel v = new JLabel(value);
        v.setFont(new Font("Dialog", Font.BOLD, 18));
        v.setForeground(Color.BLACK);
        JLabel l = new JLabel(label);
        l.setFont(new Font("Dialog", Font.PLAIN, 12));
        l.setForeground(new Color(50, 50, 50));
        p.add(v, BorderLayout.CENTER);
        p.add(l, BorderLayout.SOUTH);
        return p;
    }

    // Why Us (Center-aligned by the section wrapper)
    private JComponent createWhyUsSection() {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        JLabel title = new JLabel("Why Us?");
        title.setFont(new Font("Dialog", Font.BOLD, 18));
        title.setForeground(Color.BLACK);
        p.add(title, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(1, 4, 10, 10));
        grid.setOpaque(false);
        grid.setBorder(new EmptyBorder(20,0,0,0));
        grid.add(makeWhyCard("Transparent Pricing", "No hidden charges", "\u20B9"));
        grid.add(makeWhyCard("Wide Fleet", "Many brands & types", "\uD83D\uDE97"));
        grid.add(makeWhyCard("Sanitized Cars", "Hygiene-first", "\uD83E\uDD5A"));
        grid.add(makeWhyCard("24/7 Support", "Always available", "\u260E"));
        p.add(grid, BorderLayout.CENTER);
        return p;
    }

    private JPanel makeWhyCard(String title, String subtitle, String icon) {
        RoundedPanel card = new RoundedPanel(10, new Color(255,255,255,240));
        card.setBorder(new EmptyBorder(12,12,12,12));
        card.setLayout(new BorderLayout());
        JLabel ic = new JLabel(icon);
        ic.setFont(new Font("Dialog", Font.PLAIN, 28));
        ic.setForeground(new Color(0,90,180));
        card.add(ic, BorderLayout.WEST);

        JPanel mid = new JPanel();
        mid.setOpaque(false);
        mid.setLayout(new BoxLayout(mid, BoxLayout.Y_AXIS));
        JLabel t = new JLabel(title);
        t.setFont(new Font("Dialog", Font.BOLD, 14));
        t.setForeground(Color.BLACK);
        JLabel s = new JLabel(subtitle);
        s.setFont(new Font("Dialog", Font.PLAIN, 12));
        s.setForeground(new Color(70,70,70));
        mid.add(t);
        mid.add(s);
        card.add(mid, BorderLayout.CENTER);
        return card;
    }

    // FAQs (Center-aligned by the section wrapper)
    private JComponent createFAQSection() {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("FAQs");
        title.setFont(new Font("Dialog", Font.BOLD, 18));
        title.setForeground(Color.BLACK);
        title.setAlignmentX(Component.CENTER_ALIGNMENT); // Center alignment
        p.add(title);
        p.add(Box.createVerticalStrut(10));

        p.add(createFAQItem("How do I book a car?",
                "Select your city and dates, choose a car and confirm payment."));
        p.add(Box.createVerticalStrut(8));
        p.add(createFAQItem("Can I opt for a driver?", "Yes — choose With Driver when booking."));
        p.add(Box.createVerticalStrut(8));
        p.add(createFAQItem("Cancellation policy?", "Free cancellation up to 24 hours before pickup."));
        return p;
    }

    private JComponent createFAQItem(String q, String a) {
        RoundedPanel panel = new RoundedPanel(8, new Color(255,255,255,235));
        panel.setLayout(new BorderLayout());
        panel.setBorder(new EmptyBorder(8,8,8,8));
        JButton qb = new JButton(q + "  \u25BC");
        qb.setHorizontalAlignment(SwingConstants.LEFT);
        qb.setFocusPainted(false);
        qb.setBackground(new Color(245,245,246));
        qb.setBorder(new EmptyBorder(8,8,8,8));
        qb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        qb.setForeground(Color.BLACK);

        JLabel ans = new JLabel("<html><div style='width:820px;'>" + a + "</div></html>");
        ans.setVisible(false);
        ans.setBorder(new EmptyBorder(8,6,6,6));

        qb.addActionListener(_e -> {
            boolean vis = !ans.isVisible();
            ans.setVisible(vis);
            qb.setText(q + (vis ? "  \u25B2" : "  \u25BC"));
            revalidate(); repaint();
        });

        panel.add(qb, BorderLayout.NORTH);
        panel.add(ans, BorderLayout.CENTER);
        return panel;
    }

    // Reviews / Happy Customers (Center-aligned by the section wrapper)
    private JComponent createReviewsSection() {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        JLabel title = new JLabel("Happy Customers");
        title.setFont(new Font("Dialog", Font.BOLD, 18));
        title.setForeground(Color.BLACK);
        p.add(title, BorderLayout.NORTH);

        // ** ALIGNMENT FIX: FlowLayout.CENTER ensures review cards are centered **
        JPanel cards = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10)); 
        cards.setOpaque(false);
        cards.add(makeReviewCard("Priya", "Great service and clean cars. Booking was quick!"));
        cards.add(makeReviewCard("Rahul", "Driver was professional. Transparent pricing."));
        cards.add(makeReviewCard("Anita", "Doorstep delivery made my trip easy."));
        cards.add(makeReviewCard("Vikram", "Easy booking experience and helpful support."));
        p.add(cards, BorderLayout.CENTER);
        return p;
    }

    private JPanel makeReviewCard(String name, String text) {
    RoundedPanel card = new RoundedPanel(10, Color.WHITE);
    card.setBorder(new CompoundBorder(new LineBorder(new Color(230,230,230),1,true),
            new EmptyBorder(10,10,10,10)));
    card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
    card.setPreferredSize(new Dimension(320, 140));

    JLabel who = new JLabel(name);
    who.setFont(new Font("Dialog", Font.BOLD, 13));
    who.setForeground(Color.BLACK);
    who.setAlignmentX(Component.LEFT_ALIGNMENT);

    JLabel body = new JLabel("<html><div style='width:280px;'>" + text + "</div></html>");
    body.setFont(new Font("Dialog", Font.PLAIN, 13));
    body.setForeground(new Color(30,30,30));
    body.setAlignmentX(Component.LEFT_ALIGNMENT);

    card.add(who);
    card.add(Box.createVerticalStrut(6));
    card.add(body);
    return card;
    }

    private JLabel makeBullet(String text) {
    JLabel lbl = new JLabel("• " + text);
    lbl.setFont(new Font("Dialog", Font.PLAIN, 12));
    lbl.setForeground(new Color(20,20,20));
    return lbl;
}

    // Load image (scaled) or fallback to emoji label
    private JLabel loadImageLabel(String path, int w, int h, String fallbackEmoji) {
        try {
            File f = new File(path);
            if (f.exists()) {
                ImageIcon ic = new ImageIcon(path);
                Image img = ic.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                ImageIcon scaled = new ImageIcon(img);
                JLabel lbl = new JLabel(scaled);
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                return lbl;
            }
        } catch (Exception ignored) {}
        JLabel fallback = new JLabel(fallbackEmoji);
        fallback.setFont(new Font("Dialog", Font.PLAIN, Math.max(24, h/3)));
        fallback.setHorizontalAlignment(SwingConstants.CENTER);
        return fallback;
    }

    // Scroll to anchor index
    private void scrollToAnchor(int idx) {
        if (idx >= 0 && idx < anchors.size()) {
            Component c = anchors.get(idx);
            Rectangle r = c.getBounds();
            JScrollBar bar = scrollPane.getVerticalScrollBar();
            Point p = SwingUtilities.convertPoint(c.getParent(), r.getLocation(), contentWrapper);
            bar.setValue(Math.max(0, p.y - 10));
        }
    }

    // -------------------- Styling utilities --------------------
    private void styleTopButton(JButton b) {
        b.setBorder(new EmptyBorder(8,14,8,14));
        b.setBackground(new Color(255,255,255));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setFont(new Font("Dialog", Font.PLAIN, 13));
        b.setForeground(Color.BLACK);
            b.addMouseListener(new HoverAdapter(b));
    }

    // Black background, White text
    private void stylePrimaryButton(JButton b) {
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBackground(Color.BLACK);
        b.setForeground(Color.WHITE); 
        b.setBorder(new EmptyBorder(10,18,10,18));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setFont(new Font("Dialog", Font.BOLD, 13));
        b.addMouseListener(new MouseAdapter(){
            @Override public void mouseEntered(MouseEvent e){ b.setBackground(new Color(30,30,30)); } // Dark grey on hover
            @Override public void mouseExited(MouseEvent e){ b.setBackground(Color.BLACK); }
        });
    }

    // Black background, White text
    private void styleSmallPrimary(JButton b) {
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBackground(Color.BLACK);
        b.setForeground(Color.WHITE);
        b.setBorder(new EmptyBorder(10,18,10,18));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setFont(new Font("Dialog", Font.BOLD, 13));
        b.addMouseListener(new MouseAdapter(){
            @Override public void mouseEntered(MouseEvent e){ b.setBackground(new Color(30,30,30)); } // Dark grey on hover
            @Override public void mouseExited(MouseEvent e){ b.setBackground(Color.BLACK); }
        });
    }

    // Hover adapter for subtle hover (lighten)
    private static class HoverAdapter extends MouseAdapter {
        private final JComponent comp;
        private Color orig;
        HoverAdapter(JComponent comp) { this.comp = comp; }
        @Override
        public void mouseEntered(MouseEvent e) {
            orig = comp.getBackground();
            comp.setBackground(orig.brighter());
        }
        @Override
        public void mouseExited(MouseEvent e) {
            if (orig != null) comp.setBackground(orig);
        }
    }

    // -------------------- Visual helper classes --------------------

    // Rounded panel with background color
    static class RoundedPanel extends JPanel {
            private final Color bg;
            private final int radius;
        RoundedPanel(int radius, Color bg) {
            super();
            this.radius = radius;
            this.bg = bg;
            setOpaque(false);
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Animated background (moving translucent circles)
    class AnimatedBackgroundPanel extends JPanel {
    private final java.util.List<MovingCircle> circles = new ArrayList<>();
    private final Timer timer;
        AnimatedBackgroundPanel() {
            setOpaque(true);
            setBackground(pageOffWhite);
            Random rnd = new Random();
            for (int i = 0; i < 7; i++) {
                int size = 100 + rnd.nextInt(140);
                int x = rnd.nextInt(1200);
                int y = rnd.nextInt(800);
                double dx = (rnd.nextDouble() - 0.5) * 0.6;
                double dy = (rnd.nextDouble() - 0.5) * 0.6;
                Color c = new Color(200, 230, 255, 70 + rnd.nextInt(80));
                circles.add(new MovingCircle(x, y, size, dx, dy, c));
            }
            timer = new Timer(40, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) { move(); repaint(); }
            });
            timer.start();
        }
        private void move() {
            Dimension d = getSize();
            for (MovingCircle c : circles) {
                c.x += c.dx;
                c.y += c.dy;
                if (c.x < -c.size) c.x = d.width + c.size;
                if (c.x > d.width + c.size) c.x = -c.size;
                if (c.y < -c.size) c.y = d.height + c.size;
                if (c.y > d.height + c.size) c.y = -c.size;
            }
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            // subtle diagonal gradient
            Graphics2D g2 = (Graphics2D) g.create();
            GradientPaint gp = new GradientPaint(0,0, pageOffWhite.brighter(),
                    getWidth(), getHeight(), pageOffWhite.darker());
            g2.setPaint(gp);
            g2.fillRect(0,0,getWidth(),getHeight());
            for (MovingCircle c : circles) {
                g2.setColor(c.color);
                g2.fillOval((int)c.x, (int)c.y, c.size, c.size);
            }
            g2.dispose();
        }
    }

    static class MovingCircle {
        double x, y, dx, dy;
        final int size;
        final Color color;
        MovingCircle(int x, int y, int size, double dx, double dy, Color color) {
            this.x = x; this.y = y; this.size = size; this.dx = dx; this.dy = dy; this.color = color;
        }
    }

    public static void main(String[] args) {
        // Ensure the Swing components are created and updated on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new CarRentalMainPage2());
    }
}