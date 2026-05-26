import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//import java.lang.classfile.TypeAnnotation;
import java.util.ArrayList;
import java.util.List;

public class Admin {
    private static String username = "admin";
    private static String password = "password";

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public static class Driver {
        private String name;
        private String licenseNumber;
        private String contactNumber;

        public Driver(String name, String licenseNumber, String contactNumber) {
            this.name = name;
            this.licenseNumber = licenseNumber;
            this.contactNumber = contactNumber;
        }

        public String getName() {
            return name;
        }

        public String getLicenseNumber() {
            return licenseNumber;
        }

        public String getContactNumber() {
            return contactNumber;
        }

        public String toString() {
            return "Driver Name: " + name + ", License: " + licenseNumber + ", Contact: " + contactNumber;
        }
    }

    public static class Cab {
        private String cabNumber;
        private String model;
        private String cabType;

        public Cab(String cabNumber, String model, String cabType) {
            this.cabNumber = cabNumber;
            this.model = model;
            this.cabType = cabType;
        }

        public String getCabNumber() {
            return cabNumber;
        }

        public String getModel() {
            return model;
        }

        public String getCabType() {
            return cabType;
        }

        public String toString() {
            return "Cab Number: " + cabNumber + ", Model: " + model + ", Type: " + cabType;
        }
    }

    public static class Rental {
        private String rentalId;
        private Driver driver;
        private Cab cab;
        private int distance;
        private double fare;

        public Rental(String rentalId, Driver driver, Cab cab,int distance, double fare) {
            this.rentalId = rentalId;
            this.driver = driver;
            this.cab = cab;
            this.distance=distance;
            this.fare = fare;
        }

        public String getRentalId() {
            return rentalId;
        }

        public Driver getDriver() {
            return driver;
        }

        public Cab getCab() {
            return cab;
        }

        public int getdistance() {
            return distance;
        }
        public double getFare() {
            fare=20*distance;;
            return fare;
        }

        public String toString() {
            return "Rental ID: " + rentalId + ", Driver: " + driver.getName() + ", Cab: " + cab.getModel() + ", Fare: " + fare;
        }
    }

    public static class Trip {
        private List<Rental> pendingTrips = new ArrayList<>();
        private List<Rental> ongoingTrips = new ArrayList<>();
        private List<Rental> completedTrips = new ArrayList<>();

        public void addPendingTrip(Rental rental) {
            pendingTrips.add(rental);
        }

        public void startTrip(Rental rental) {
            if (pendingTrips.remove(rental)) {
                ongoingTrips.add(rental);
            }
        }

        public void completeTrip(Rental rental) {
            if (ongoingTrips.remove(rental)) {
                completedTrips.add(rental);
            }
        }

        public List<Rental> getPendingTrips() {
            return pendingTrips;
        }

        public List<Rental> getOngoingTrips() {
            return ongoingTrips;
        }

        public List<Rental> getCompletedTrips() {
            return completedTrips;
        }

        public void displayPendingTrips() {
            System.out.println("Pending Trips:");
            for (Rental rental : pendingTrips) {
                System.out.println(rental);
            }
        }

        public void displayOngoingTrips() {
            System.out.println("Ongoing Trips:");
            for (Rental rental : ongoingTrips) {
                System.out.println(rental);
            }
        }

        public void displayCompletedTrips() {
            System.out.println("Completed Trips:");
            for (Rental rental : completedTrips) {
                System.out.println(rental);
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Cab Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel label = new JLabel("Login");
        label.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(label);

        JTextField usernameField = new JTextField(20);
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);

        JPasswordField passwordField = new JPasswordField(20);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                if (true) {
                    // Login successful, display main menu
                    frame.getContentPane().removeAll();
                    frame.add(createMainMenu());
                    frame.revalidate();
                    frame.repaint();
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid login credentials");
                }
            }
        });
        panel.add(loginButton);

        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }

    private static JPanel createMainMenu() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel label = new JLabel("Main Menu");
        label.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(label);

        JButton addDriverButton = new JButton("Add Driver");
        addDriverButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Display add driver form
                JFrame frame = new JFrame("Add Driver");
                frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                frame.setSize(400, 300);

                JPanel panel = new JPanel();
                panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

                JTextField nameField = new JTextField(20);
                panel.add(new JLabel("Name:"));
                panel.add(nameField);

                JTextField licenseNumberField = new JTextField(20);
                panel.add(new JLabel("License Number:"));
                panel.add(licenseNumberField);

                JTextField contactNumberField = new JTextField(20);
                panel.add(new JLabel("Contact Number:"));
                panel.add(contactNumberField);

                JButton addButton = new JButton("Add");
                addButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Add driver to database
                        String name = nameField.getText();
                        String licenseNumber = licenseNumberField.getText();
                        String contactNumber = contactNumberField.getText();
                        Driver driver = new Driver(name, licenseNumber, contactNumber);
                        // Add driver to database
                        JOptionPane.showMessageDialog(frame, "Driver added successfully");
                        frame.dispose();
                    }
                });
                panel.add(addButton);

                frame.getContentPane().add(panel);
                frame.setVisible(true);
            }
        });
        panel.add(addDriverButton);

        JButton addCabButton = new JButton("Add Cab");
        addCabButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Display add cab form
                JFrame frame = new JFrame("Add Cab");
                frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                frame.setSize(400, 300);

                JPanel panel = new JPanel();
                panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

                JTextField cabNumberField = new JTextField(20);
                panel.add(new JLabel("Cab Number:"));
                panel.add(cabNumberField);

                JTextField modelField = new JTextField(20);
                panel.add(new JLabel("Model:"));
                panel.add(modelField);

                JTextField cabTypeField = new JTextField(20);
                panel.add(new JLabel("Cab Type:"));
                panel.add(cabTypeField);

                JButton addButton = new JButton("Add");
                addButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Add cab to database
                        String cabNumber = cabNumberField.getText();
                        String model = modelField.getText();
                        String cabType = cabTypeField.getText();
                        Cab cab = new Cab(cabNumber, model, cabType);
                        // Add cab to database
                        JOptionPane.showMessageDialog(frame, "Cab added successfully");
                        frame.dispose();
                    }
                });
                panel.add(addButton);

                frame.getContentPane().add(panel);
                frame.setVisible(true);
            }
        });
        panel.add(addCabButton);

        JButton addRentalButton = new JButton("Add Rental");
        addRentalButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Display add rental form
                JFrame frame = new JFrame("Add Rental");
                frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                frame.setSize(400, 300);

                JPanel panel = new JPanel();
                panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

                JTextField rentalIdField = new JTextField(20);
                panel.add(new JLabel("Rental ID:"));
                panel.add(rentalIdField);

                JTextField driverNameField = new JTextField(20);
                panel.add(new JLabel("Driver Name:"));
                panel.add(driverNameField);

                JTextField cabNumberField = new JTextField(20);
                panel.add(new JLabel("Cab Number:"));
                panel.add(cabNumberField);

                JTextField distance = new JTextField(20);
                panel.add(new JLabel("Enter Distance in Km"));
                panel.add(distance);

                JLabel label = new JLabel("Fare :");
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setInheritsPopupMenu(false);
        panel.add(label);

                JButton addButton = new JButton("Add");
                addButton.addActionListener(new ActionListener()
                 {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Add rental to database
                        String rentalId = rentalIdField.getText();
                        String driverName = driverNameField.getText();
                        String cabNumber = cabNumberField.getText();
                        int distancee = Integer.parseInt(distance.getText());
                        double fare=Integer.parseInt(label.getText());
                        Rental rental = new Rental(rentalId, new Driver(driverName, "LICENSE123", "9876543210"), new Cab(cabNumber, "Toyota", "Sedan"),distancee, fare);
                        // Add rental to database
                        JOptionPane.showMessageDialog(frame, "Rental added successfully");
                        frame.dispose();
                    }
                });
                panel.add(addButton);

                frame.getContentPane().add(panel);
                frame.setVisible(true);
            }
        });
        panel.add(addRentalButton);

        JButton startTripButton = new JButton("Start Trip");
        startTripButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Display start trip form
                JFrame frame = new JFrame("Start Trip");
                frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                frame.setSize(400, 300);

                JPanel panel = new JPanel();
                panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

                JTextField rentalIdField = new JTextField(20);
                panel.add(new JLabel("Rental ID:"));
                panel.add(rentalIdField);

                JButton startButton = new JButton("Start");
                startButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Start trip
                        String rentalId = rentalIdField.getText();
                        Rental rental = new Rental(rentalId, new Driver("Example", "LICENSE123", "9876543210"), new Cab("CAB123", "Toyota", "Sedan"),5,20);
                        // Start trip
                        JOptionPane.showMessageDialog(frame, "Trip started successfully");
                        frame.dispose();
                    }
                });
                panel.add(startButton);

                frame.getContentPane().add(panel);
                frame.setVisible(true);
            }
        });
        panel.add(startTripButton);

        JButton completeTripButton = new JButton("Complete Trip");
        completeTripButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Display complete trip form
                JFrame frame = new JFrame("Complete Trip");
                frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                frame.setSize(400, 300);

                JPanel panel = new JPanel();
                panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

                JTextField rentalIdField = new JTextField(20);
                panel.add(new JLabel("Rental ID:"));
                panel.add(rentalIdField);

                JButton completeButton = new JButton("Complete");
                completeButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Complete trip
                        String rentalId = rentalIdField.getText();
                        Rental rental = new Rental(rentalId, new Driver("Example", "LICENSE123", "9876543210"), new Cab("CAB123", "Toyota", "Sedan"),25, 500.0);
                        // Complete trip
                        JOptionPane.showMessageDialog(frame, "Trip completed successfully");
                        frame.dispose();
                    }
                });
                panel.add(completeButton);

                frame.getContentPane().add(panel);
                frame.setVisible(true);
            }
        });
        panel.add(completeTripButton);

        JButton viewTripsButton = new JButton("View Trips");
        viewTripsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Display view trips form
                JFrame frame = new JFrame("View Trips");
                frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                frame.setSize(400, 300);

                JPanel panel = new JPanel();
                panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

                JButton pendingTripsButton = new JButton("Pending Trips");
                pendingTripsButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Display pending trips
                        Trip trip = new Trip();
                        trip.displayPendingTrips();
                    }
                });
                panel.add(pendingTripsButton);

                JButton ongoingTripsButton = new JButton("Ongoing Trips");
                ongoingTripsButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Display ongoing trips
                        Trip trip = new Trip();
                        trip.displayOngoingTrips();
                    }
                });
                panel.add(ongoingTripsButton);

                JButton completedTripsButton = new JButton("Completed Trips");
                completedTripsButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Display completed trips
                        Trip trip = new Trip();
                        trip.displayCompletedTrips();
                    }
                });
                panel.add(completedTripsButton);

                frame.getContentPane().add(panel);
                frame.setVisible(true);
            }
        });
        panel.add(viewTripsButton);

        return panel;
    }
}