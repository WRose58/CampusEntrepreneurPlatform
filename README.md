              Campus Entrepreneur Success Platform
An Android mobile application built to help student entrepreneurs manage customers, track sales performance, and grow their businesses — all from one place.
About the Project
Campus Entrepreneur Success Platform is designed for students running small businesses on campus. It brings together customer management, business analytics, loyalty rewards, and reporting tools into a single, easy-to-use app, helping entrepreneurs make informed decisions without needing separate tools for each task.
Tech Stack
•	Language: Java
•	IDE: Android Studio
•	Database & Backend: Firebase (Firestore)
•	Charts: MPAndroidChart
Team
Member	ID	Module
Abigael Gichuhi	669242	Dashboard & Reports
Rose Wamae	668882	Customer Module
Annette Nyambura	669456	Loyalty & Collaboration Module
Features
Customer Module
•	Customer Registration – secure account creation for students, staff, and other users
•	Customer List – view all registered customers at a glance
•	Search Customers – find records quickly by name, email, or phone number
•	Customer Profile – view/update personal details and purchase history
•	Edit/Delete Customer – keep the database accurate by updating or removing records
•	Customer Database – central, secure storage for all customer data
Loyalty & Collaboration Module
•	View and award loyalty points as sales happen
•	Redeem points for rewards (e.g. printing credit), with balances updating live from the database
•	Send and accept collaboration requests with other businesses, tracked as pending/accepted in the database
Dashboard & Reports Module
•	Dashboard – overview of Total Sales, Customers, Products Sold, and Best-Selling Product, plus quick links to Analytics, Reports, Settings, Charts, and Notifications
•	Analytics (Overview) – summary cards for sales, customers, products sold, and top product
•	Analytics (Performance Details) – sales breakdown, top product categories, and performance trends in a scrollable view
•	Reports – generate Monthly Sales, Customer, and Inventory reports; export to PDF, Excel, or CSV; view recent reports and their status
•	Settings & Dark Mode – edit profile, change password, manage notifications, access Help & Support, and toggle a persistent Dark Mode (via AppCompatDelegate)
•	Notification Preferences – enable/disable notifications with instant Toast confirmation
•	Help & Support – interactive placeholder for future FAQs, guides, and contact support
•	Notifications – view recent business updates (orders, sales milestones, reports, inventory) with a Clear Notifications option
•	Business Charts – Line Chart (monthly sales trends), Bar Chart (customer growth), and Pie Chart (product category distribution), with a summary of key insights
Getting Started
Prerequisites
•	Android Studio (latest stable version)
•	A Firebase project with Firestore enabled
•	Your own google-services.json file (not included in this repo for security)
Setup
1.	Clone the repository
git clone https://github.com/<your-org>/campus-entrepreneur-platform.git
2.	Open the project in Android Studio.
3.	Add your google-services.json file to the app/ directory.
4.	Sync Gradle and build the project.
5.	Run on an emulator or physical device.
Project Structure
app/
 Rose – Customer Module
 Annette – Loyalty & Collaboration Module
Abigael – Dashboard & Reports Module
 Business Charts (MPAndroidChart)
 Settings, Dark Mode, Notifications
Contributing
This is an academic group project for USIU-A. Team members should branch off main for feature work and open a pull request for review before merging.
License
This project was developed for academic purposes as part of coursework at United States International University-Africa (USIU-A).

