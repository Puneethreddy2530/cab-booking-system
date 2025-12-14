# 🚖 Cab Booking System

A feature-rich Java Swing-based desktop application for booking cabs with an interactive map interface, user authentication, and persistent data storage.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-GUI-blue?style=for-the-badge)

## 📋 Table of Contents
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Installation](#-installation)
- [Usage](#-usage)
- [Application Screens](#-application-screens)
- [Code Architecture](#-code-architecture)
- [Contributing](#-contributing)
- [License](#-license)

## ✨ Features

### User Management
- ✅ **User Registration** - Create new accounts with full profile details
- ✅ **User Login** - Secure authentication system
- ✅ **Persistent Storage** - User data saved using Java serialization
- ✅ **Profile Management** - Store user details including name, email, phone, location, and DOB

### Booking System
- 🚗 **Multiple Cab Categories** - Economy, Premium, and Luxury options
- 📍 **Interactive Map** - Visual route display with 25+ predefined locations
- 💰 **Dynamic Fare Calculation** - Based on distance and cab category
- ⏱️ **ETA Estimation** - Estimated time of arrival for each booking
- 📊 **Booking History** - Track all user bookings with detailed information
- 🎨 **Emoji Support** - Visual cab type indicators (🚗 Economy, 🚙 Premium, 🏎️ Luxury)

### User Interface
- 🎨 **Modern Indigo Theme** - Professional gradient design
- 🔄 **Smooth Navigation** - CardLayout-based screen transitions
- 🖱️ **Responsive Design** - Clean and intuitive interface
- 💎 **Frosted Glass Effect** - Modern glassmorphism UI elements

## 🛠️ Tech Stack

- **Language:** Java (JDK 8+)
- **GUI Framework:** Java Swing
- **Data Persistence:** Java Serialization
- **Build System:** Standard Java compilation
- **Design Pattern:** MVC (Model-View-Controller)

## 📁 Project Structure

```
cab-booking/
├── backend/
│   ├── Backend.java          # Core business logic and data management
│   ├── User.java              # User model (Serializable)
│   ├── Cab.java               # Cab model
│   ├── Booking.java           # Booking model
│   └── PrintUsers.java        # Utility for debugging user data
├── frontend/
│   ├── CabBookingApp.java     # Main application entry point
│   ├── LaunchPanel.java       # Splash screen
│   ├── LoginPanel.java        # User login interface
│   ├── RegisterPanel.java     # User registration interface
│   ├── MapPanel.java          # Interactive map and booking interface
│   ├── MapCanvas.java         # Custom canvas for map rendering
│   ├── JourneyPanel.java      # Booking confirmation and history
│   └── TileProvider.java      # Map tile management
├── bin/                       # Compiled .class files
├── users.ser                  # Serialized user data (generated)
└── run.bat                    # Windows batch file to run the application
```

## 🚀 Installation

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Windows OS (for run.bat) or any Java-compatible OS

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/Puneethreddy2530/cab-booking-system.git
   cd cab-booking-system
   ```

2. **Compile the project**
   ```bash
   # On Windows
   javac -d bin -sourcepath . backend/*.java frontend/*.java
   
   # On Linux/Mac
   javac -d bin -sourcepath . backend/*.java frontend/*.java
   ```

3. **Run the application**
   
   **Windows:**
   ```bash
   run.bat
   ```
   
   **Linux/Mac:**
   ```bash
   java -cp bin frontend.CabBookingApp
   ```

## 📖 Usage

### First Time Setup

1. **Launch the Application**
   - The splash screen will appear briefly
   - You'll be redirected to the login screen

2. **Create an Account**
   - Click "Sign Up" button
   - Fill in all required details:
     - Full Name
     - Username (unique)
     - Password
     - Email
     - Phone Number
     - Location
     - Date of Birth
   - Click "Register"

3. **Login**
   - Enter your username and password
   - Click "Login"

### Booking a Cab

1. **Select Locations**
   - Click "Source" button to select your pickup location
   - Click "Destination" button to select your drop-off location
   - Choose from 25+ available locations including:
     - SRM University, Chennai Central, Pondicherry, etc.

2. **View Route**
   - Click "Show Path" to visualize the route on the map
   - The map will display your source and destination with a connecting line

3. **Choose a Cab**
   - Browse available cabs in the left panel:
     - 🚗 **Economy** - Swift Dzire
     - 🚙 **Premium** - Honda City
     - 🏎️ **Luxury** - BMW 5 Series
   - Cabs are automatically sorted by category

4. **Confirm Booking**
   - Select your preferred cab
   - Click "Book Selected Cab"
   - View booking details including:
     - Booking ID
     - Estimated Fare
     - Estimated Time of Arrival (ETA)

5. **View History**
   - Access your booking history from the Journey Panel
   - See all past bookings with complete details

### Default Test Account
- **Username:** `test`
- **Password:** `pass`

## 📱 Application Screens

### 1. Splash Screen (LaunchPanel)
- Quick animated logo/title display
- Auto-transitions to login after 1 second

### 2. Login Screen
- Elegant frosted glass design
- Username and password fields
- Navigation to registration

### 3. Registration Screen
- Comprehensive user details form
- Input validation
- Duplicate username prevention

### 4. Map & Booking Screen
- Interactive map canvas
- Location selection dialogs
- Real-time route visualization
- Cab selection list with emojis
- Booking confirmation

### 5. Journey/History Screen
- Booking summary
- Complete trip details
- Historical booking records

## 🏗️ Code Architecture

### Backend Components

#### Backend.java
- **Responsibilities:**
  - User management (registration, login, authentication)
  - Cab inventory management
  - Booking management
  - Data persistence (serialization/deserialization)
- **Key Methods:**
  - `registerUser(User u)` - Adds user and saves to disk
  - `login(String username, String pwd)` - Authenticates user
  - `getCabs()` - Returns available cabs
  - `addBooking(Booking b)` - Records new booking
  - `saveUsers()` / `loadUsers()` - Handles persistence

#### User.java
- **Implements:** `Serializable`
- **Fields:** fullName, username, email, location, password, phone, DOB
- **Purpose:** Represents user entity with immutable fields

#### Cab.java
- **Fields:** id, displayName, category
- **Purpose:** Represents cab entity with type categorization

#### Booking.java
- **Fields:** bookingId, username, cabId, source, destination, bookingTime, fare, etaMinutes, cab
- **Features:** Auto-incrementing booking IDs starting from BKG1001

### Frontend Components

#### CabBookingApp.java
- **Pattern:** Main controller/coordinator
- **Responsibilities:**
  - CardLayout management for screen navigation
  - Backend integration
  - User session management
  - Lazy initialization of heavy components (MapPanel)
- **Key Features:**
  - Prevents startup lag by deferring map component loading
  - Centralized navigation system

#### Login & Registration Panels
- **UI Features:**
  - Indigo gradient backgrounds
  - Glassmorphism effects
  - Custom-styled input fields
  - Professional white buttons with rounded corners

#### MapPanel.java
- **Highlights:**
  - 25+ predefined locations with coordinates
  - Distance-based fare calculation
  - Dynamic ETA generation
  - Custom cab list renderer with emojis
  - Interactive location selection dialogs
  - Route visualization on canvas

#### MapCanvas.java
- **Rendering:**
  - Custom Graphics2D drawing
  - Route lines between locations
  - Location markers
  - Indigo-themed visuals

## 🎨 Design Patterns & Best Practices

### Design Patterns Used
1. **MVC Pattern** - Separation of backend logic and frontend UI
2. **Singleton-like Pattern** - Single Backend instance shared across panels
3. **Observer Pattern** - ActionListeners for UI events
4. **Builder Pattern** - Component construction in UI panels

### Code Quality Features
- ✅ **Immutability** - Final fields in model classes
- ✅ **Encapsulation** - Private fields with public getters
- ✅ **Serialization** - Persistent user data across sessions
- ✅ **Error Handling** - Try-catch blocks for I/O operations
- ✅ **Input Validation** - Username uniqueness, empty field checks
- ✅ **Performance Optimization** - Lazy loading of heavy UI components

## 🔧 Configuration

### Customizing Cab Types
Edit `Backend.java` in the `initSampleCabs()` method:
```java
cabs.add(new Cab("C104", "Mercedes S-Class - ULTRA", "Ultra"));
```

### Adding New Locations
Edit `MapPanel.java`:
```java
// Add to ALL_DESTINATIONS array
private final String[] ALL_DESTINATIONS = {
    "Your New Location", ...
};

// Add distance (km from SRM University)
LOCATION_DISTANCES.put("Your New Location", 100.0);

// Add map coordinates (x, y)
LOCATION_COORDINATES.put("Your New Location", new Point(200, 200));
```

### Fare Calculation Formula
Located in `MapPanel.java`:
```java
double baseFarePerKm = 10 + random.nextInt(5);  // ₹10-₹14/km
double fare = distance * baseFarePerKm * categoryMultiplier;
// Economy: 1.0x, Premium: 1.5x, Luxury: 2.5x
```

## 🐛 Known Issues & Limitations

- Map is 2D representation, not integrated with real mapping services
- Locations are hardcoded (not dynamically loaded)
- No real-time cab tracking
- Single-user desktop application (no network/multi-user support)
- Basic authentication (passwords stored without hashing)

## 🚀 Future Enhancements

- [ ] Integration with real map APIs (Google Maps, OpenStreetMap)
- [ ] Password encryption/hashing
- [ ] Database integration (MySQL, PostgreSQL)
- [ ] Real-time cab tracking
- [ ] Payment gateway integration
- [ ] SMS/Email notifications
- [ ] Multi-user concurrent bookings
- [ ] Admin panel for cab/user management
- [ ] Ride rating and reviews
- [ ] Driver assignment system

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

**Puneeth Reddy**
- GitHub: [@Puneethreddy2530](https://github.com/Puneethreddy2530)

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📞 Support

For support, email your.email@example.com or create an issue in the repository.

---

⭐ **If you find this project useful, please consider giving it a star!** ⭐
