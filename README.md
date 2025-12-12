# 🍽️ Canteen Food Rating App

A simple **Java Swing GUI application** that enables users to rate and provide feedback on canteen food items. This application offers an interactive and user-friendly interface for collecting ratings on various meals served in a canteen.

---

## ✨ Features

- **Food Item Selection** – Choose from a curated list of 8 food items (Fried Rice, Chicken Curry, Noodles, Veg Thali, Samosa, Tea, Coffee, Juice)
- **Interactive Rating Slider** – Rate food items on a scale of 1 to 5 with visual tick marks and labels
- **Feedback Section** – Add optional written feedback with word wrapping support
- **Rating History** – View all submitted ratings and feedback in a scrollable list
- **Clear Function** – Remove all entries with a single button click
- **User Confirmation** – Pop-up notification confirming successful submission
- **Responsive GUI** – Clean layout using Java Swing components with BorderLayout

---

## 🧱 Tech Stack

- **Language:** Java
- **GUI Framework:** Swing (javax.swing.*)
- **Layout Management:** BorderLayout, GridLayout
- **Event Handling:** ActionListener, AWTEvent

**Requirements:**
- Java Development Kit (JDK) 8 or higher

---

## 📦 Installation

### Prerequisites
Ensure you have Java installed on your system. Check by running:
```bash
java -version
javac -version
```

### Steps to Run

1. **Save the code** as `CanteenRatingApp.java`

2. **Compile the program:**
   ```bash
   javac CanteenRatingApp.java
   ```

3. **Run the application:**
   ```bash
   java CanteenRatingApp
   ```

The application window will open automatically.

---

## 🎮 How to Use

1. **Select a Food Item** – Click the dropdown menu and choose any food item from the list
2. **Set a Rating** – Adjust the slider to rate from 1 (poor) to 5 (excellent)
3. **Add Feedback** (Optional) – Type comments about the food quality in the feedback text area
4. **Submit Rating** – Click the "Submit Rating" button to add the entry to the list
5. **View Ratings** – All submitted ratings appear in the center list with details (Food name, Rating, Feedback)
6. **Clear All** – Click "Clear" to remove all entries and start fresh

---

## 🖼️ Application Layout

```
┌─────────────────────────────────────────┐
│   Canteen Food Rating App               │
├─────────────────────────────────────────┤
│  Select Food Item:  [Dropdown ▼]        │
│  Rate (1 to 5):     [━━━━●━━━━]         │
│  Feedback:          [Text Area]         │
├─────────────────────────────────────────┤
│  [Rating 1 - Fried Rice | Rating: 4 ... │
│   Rating 2 - Tea | Rating: 5 | Feedb... │
│   Rating 3 - Noodles | Rating: 3 | ...] │
├─────────────────────────────────────────┤
│  [Submit Rating]  [Clear]               │
└─────────────────────────────────────────┘
```

---

## 💡 Example Usage

**Scenario:** Rating a meal in the canteen

| Step | Action | Result |
|------|--------|--------|
| 1 | Select "Fried Rice" from dropdown | Food item selected |
| 2 | Slide to 4 (out of 5) | Rating set to 4 |
| 3 | Type "Delicious, crispy texture" | Feedback entered |
| 4 | Click "Submit Rating" | Entry added to list, confirmation shown |
| 5 | Feedback area clears | Ready for next rating |

---

## 🔧 Component Breakdown

| Component | Purpose |
|-----------|---------|
| `JComboBox<String>` | Dropdown to select food items |
| `JSlider` | Interactive slider for 1-5 rating |
| `JTextArea` | Multi-line text input for feedback |
| `JList<String>` | Display submitted ratings |
| `DefaultListModel<String>` | Data model for storing ratings |
| `JButton` | Submit and Clear action buttons |

---

## 🚀 Future Enhancements

- 📊 **Statistics Dashboard** – Display average ratings per food item
- 💾 **Data Persistence** – Save ratings to a file or database
- 🎨 **Theme Support** – Add dark mode and custom color themes
- 🗑️ **Delete Individual Entries** – Remove specific ratings from the list
- 📅 **Timestamp** – Record when each rating was submitted
- ⭐ **Star Rating System** – Visual star-based rating instead of slider
- 🔍 **Search & Filter** – Find ratings by food item or rating range
- 📈 **Export Ratings** – Generate reports in CSV or PDF format

---

## 📝 Code Structure

The application follows a single-class architecture:

- **Constructor** – Initializes UI components and layouts
- **Top Panel** – Contains food selection, rating slider, and feedback area
- **Center Panel** – Displays the list of all submitted ratings
- **Bottom Panel** – Contains action buttons (Submit, Clear)
- **Event Listeners** – Handle button clicks and user interactions
- **Main Method** – Entry point; launches the GUI using SwingUtilities

---

## 🤝 Contributing

Feel free to fork this project and make improvements! Some ideas:
- Add database integration
- Implement data export functionality
- Create a web version using Spring Boot
- Add user authentication

---

## 📄 License

This project is **open-source** and available for educational and personal use.

---

## 👨‍💻 Author

Developed as an educational Java Swing project demonstrating GUI design and event-driven programming concepts.

---

## ❓ FAQ

**Q: Can I add more food items to the dropdown?**  
A: Yes! Modify the food item array in the `JComboBox` constructor to include new items.

**Q: Is the feedback mandatory?**  
A: No, feedback is optional. If left blank, "None" will be displayed.

**Q: Can I save the ratings to a file?**  
A: Currently, ratings are only stored in memory. You can enhance the app to export to CSV or database.

**Q: What Java version do I need?**  
A: Java 8 or higher is recommended for this application.

---

## 📧 Support

For issues or questions, please refer to the code comments or reach out through your preferred contact method.

---

**Happy Rating! 🎉**
