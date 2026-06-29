package com.sim.detector;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Class representing a virtual SIM Card with Global Network Support
class SIMCard {
    private String iccid;       
    private String imsi;        
    private String mcc;         
    private String carrierName; 

    public SIMCard(String iccid, String imsi, String mcc, String carrierName) {
        this.iccid = iccid;
        this.imsi = imsi;
        this.mcc = mcc;
        this.carrierName = carrierName;
    }

    public String getIccid() { return iccid; }
    public String getImsi() { return imsi; }
    public String getMcc() { return mcc; }
    public String getCarrierName() { return carrierName; }

    public boolean isValid() {
        return (iccid.length() >= 19 && iccid.length() <= 20) && (imsi.length() == 15);
    }

    // Expanded Global Database powered by Gemini logic
    public String getCountryName() {
        switch (mcc) {
            case "404": case "405": return "India";
            case "310": case "311": case "312": return "United States";
            case "234": case "235": return "United Kingdom";
            case "505": return "Australia";
            case "208": return "France";
            case "262": return "Germany";
            case "440": case "441": return "Japan";
            case "724": return "Brazil";
            case "302": return "Canada";
            case "460": return "China";
            case "655": return "South Africa";
            case "222": return "Italy";
            case "450": return "South Korea";
            case "250": return "Russia";
            case "334": return "Mexico";
            case "520": return "Thailand";
            case "602": return "Egypt";
            case "510": return "Indonesia";
            default: return "International Roaming / Unknown Jurisdiction";
        }
    }
}

public class SIMDetector {
    
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "telecom123";
    private static final String LOG_FILE = "sim_logs.txt";

    private static void logActivity(String message) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
            String timestamp = LocalDateTime.now().toString();
            fw.write("[" + timestamp + "] " + message + "\n");
        } catch (IOException e) {
            System.out.println("⚠️ Warning: Failed to write to log file.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("  SECURE GLOBAL PORTAL - SIM DETECTOR    ");
        System.out.println("=========================================");
        
        int attemptsRemaining = 3;
        boolean loggedIn = false;

        while (attemptsRemaining > 0 && !loggedIn) {
            System.out.print("Enter Admin Username: ");
            String inputUser = scanner.next();
            
            System.out.print("Enter Admin Password: ");
            String inputPass = scanner.next();
            
            if (inputUser.equals(ADMIN_USERNAME) && inputPass.equals(ADMIN_PASSWORD)) {
                loggedIn = true;
                System.out.println("\n🔓 ACCESS GRANTED. Welcome, Network Operator.");
                System.out.println("-----------------------------------------\n");
                logActivity("Operator logged in successfully.");
            } else {
                attemptsRemaining--;
                System.out.println("❌ ACCESS DENIED! Invalid credentials.");
                logActivity("Unauthorized authentication attempt: " + inputUser);
                if (attemptsRemaining > 0) {
                    System.out.println("Attempts remaining: " + attemptsRemaining + "\n");
                }
            }
        }

        if (!loggedIn) {
            System.out.println("⚠️ SYSTEM LOCKED. Incident reported to security.");
            logActivity("CRITICAL: System lockout triggered.");
            scanner.close();
            return; 
        }

        // Expanded Mock Data Set containing Global SIM signatures
        List<SIMCard> mockDatabase = new ArrayList<>();
        mockDatabase.add(new SIMCard("8991123456789012345", "404451234567890", "404", "Jio / Airtel (India)"));
        mockDatabase.add(new SIMCard("8901410321111851072", "310260123456789", "310", "AT&T / Verizon (USA)"));
        mockDatabase.add(new SIMCard("8944101234567890", "234301234567890", "234", "Vodafone / EE (UK)")); 
        mockDatabase.add(new SIMCard("8933201234567890123", "440100123456789", "440", "NTT Docomo (Japan)"));
        mockDatabase.add(new SIMCard("8955101234567890124", "302720123456789", "302", "Rogers / Bell (Canada)"));
        mockDatabase.add(new SIMCard("8949101234567890125", "262010123456789", "262", "Deutsche Telekom (Germany)"));

        System.out.println("=== GLOBAL SIM SCANNER REGISTRY ===");
        System.out.println("Available physical slot profiles:");
        for (int i = 0; i < mockDatabase.size(); i++) {
            System.out.println(" Slot [" + (i + 1) + "] -> " + mockDatabase.get(i).getCarrierName());
        }
        System.out.println(" Slot [" + (mockDatabase.size() + 1) + "] -> Empty Slot Profile");

        System.out.print("\nSelect target slot for hardware simulation diagnostic: ");
        int choice = scanner.nextInt();

        System.out.println("\n[Diagnostic] Querying ICCID registrar over AT interface...");
        try {
            Thread.sleep(1200); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (choice > 0 && choice <= mockDatabase.size()) {
            SIMCard insertedSIM = mockDatabase.get(choice - 1);
            
            System.out.println("✔️ TELEMETRY ACQUIRED!");
            System.out.println("------------------------------------");
            System.out.println("ICCID String:      " + insertedSIM.getIccid());
            System.out.println("IMSI Segment:      " + insertedSIM.getImsi());
            System.out.println("Geographic Node:   " + insertedSIM.getCountryName() + " (MCC: " + insertedSIM.getMcc() + ")");
            System.out.println("Provisioned Host:  " + insertedSIM.getCarrierName());
            
            String validityStatus = insertedSIM.isValid() ? "VERIFIED" : "INTEGRITY_COMPROMISED";
            if (insertedSIM.isValid()) {
                System.out.println("Hardware Profile:  VALID - Network registration cleared.");
            } else {
                System.out.println("Hardware Profile:  ALERT - Malformed payload length.");
            }
            System.out.println("------------------------------------");
            
            logActivity("Scan Successful - Node: " + insertedSIM.getCountryName() + " | Profile: " + validityStatus);
            
        } else if (choice == mockDatabase.size() + 1) {
            System.out.println("❌ DIAGNOSTIC FAILURE: NO TRANSCEIVER INTERFACE DETECTED.");
            logActivity("Scan Failed - Hardware profile empty.");
        } else {
            System.out.println("⚠️ Unknown command matrix parameter.");
            logActivity("Invalid memory pointer index requested.");
        }

        scanner.close();
    }
}
