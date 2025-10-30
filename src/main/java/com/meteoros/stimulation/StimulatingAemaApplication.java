package com.meteoros.stimulation;

import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import com.meteoros.fetcher.AuthService;
import com.meteoros.fetcher.DeviceBasic;
import com.meteoros.fetcher.DeviceService;
import com.meteoros.fetcher.ExcelService;


@SpringBootApplication
@ComponentScan("com.meteoros")
public class StimulatingAemaApplication implements CommandLineRunner{
	 @Autowired
	    private AuthService authService;

	    @Autowired
	    private DeviceService deviceService;
	    @Autowired
	    private ExcelService excelService;

	public static void main(String[] args) {
		SpringApplication.run(StimulatingAemaApplication.class, args);
	}

	 @Override
	    public void run(String... args) throws Exception {
		  Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Base URL (http://127.0.0.1:8080): ");
	        String baseUrl = sc.nextLine().trim();

	        System.out.print("Enter Username (tenant@***.org) : ");
	        String username = sc.nextLine().trim();

	        System.out.print("Enter Password: ");
	        String password = sc.nextLine().trim();

	        String token = authService.authenticate(baseUrl, username, password);

	        if (token == null) {
	            System.out.println("Authentication Failed");
	            return;
	        }

	        System.out.println("\nLogin Successful!");

	        System.out.print("\nEnter Device Profile (e.g. AEMA): ");
	        String type = sc.nextLine().trim();

	        List<DeviceBasic> devices = deviceService.getDeviceBasics(baseUrl, token, type);

	        excelService.writeDeviceAccessExcel(devices);
	     

	        String excelPath = "src/main/resources/device_access.xlsx";

	        List<DeviceInfo> list = ExcelReader.readDevices(excelPath);

	        System.out.println("Loaded devices = " + list.size());

	        ExecutorService executor = Executors.newFixedThreadPool(21);  // 20 parallel threads
	        sc.close();

	        while (true) {

	            for (DeviceInfo device : list) {
	                executor.submit(() -> {
	                    TelemetrySender.send(device.getCredentialId(), device.getName());
	                });
	            }

	            System.out.println("Batch complete… waiting 3 minutes\n");
	            Thread.sleep(3 * 60 * 1000);
	        }
	    }
	}

		
	

