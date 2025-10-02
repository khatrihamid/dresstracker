# Satindress Tracker

A comprehensive Android application for tracking the complete lifecycle of dress manufacturing business - from raw material purchase to final sales and profit analysis.

## 🎯 Features

### 📦 **Purchase Management**
- Record cloth purchases with supplier details
- Track meters, rates, and total costs
- Payment status tracking (Paid/Pending)
- Cloth type management with custom types

### 🎨 **Set Templates & Creation**
- Create reusable set templates
- Define cloth type and meters per set
- Allocate meters from purchased batches
- Track leftover materials after set creation

### ⚙️ **Processing Board**
- **Sutarang** → **Bandhai** → **Coloring** workflow
- Track processing stages with worker assignments
- Monitor cycle times and costs per stage
- Visual kanban-style board with color-coded stages

### 📉 **Loss Management**
- Record losses after coloring stage
- Track loss sets and meters with reasons
- Adjust finished quantities automatically

### 💰 **Sales & Receipts**
- Create sales records for finished sets
- Track customer information and pricing
- Record receipts and payment modes
- Monitor pending vs received sales

### 💳 **Payments & Receipts Master**
- Central payment management for workers
- Receipt tracking for customers
- Payment mode tracking (Cash, UPI, Bank Transfer)
- Summary dashboards with totals

### 📊 **Reports & Profit Analysis**
- Real-time profit calculation per batch
- Cost breakdown (Raw materials + Processing costs)
- Profit percentage analysis
- Stage-wise cost allocation

### 💾 **Backup & Export**
- CSV export for all data tables
- Database backup functionality
- Git backup instructions
- Data portability and analysis

## 🏗️ **Architecture**

- **UI**: Jetpack Compose with Material3 design
- **Database**: Room with SQLite
- **Dependency Injection**: Hilt
- **Architecture**: MVVM with StateFlow
- **Language**: Kotlin
- **Minimum SDK**: API 31 (Android 12)

## 🎨 **Design System**

### Color Palette
- **Purchase**: Blue (#0369A1) - Primary operations
- **Set Creation**: Teal (#0EA5A1) - Template management
- **Sutarang**: Yellow (#F59E0B) - First processing stage
- **Bandhai**: Orange (#FB923C) - Second processing stage
- **Coloring**: Pink (#EC4899) - Final processing stage
- **Sales**: Purple (#7C3AED) - Revenue operations

### Typography
- Custom typography scale optimized for business data
- Clear hierarchy for financial information
- Accessible contrast ratios

## 📱 **Screens**

1. **Dashboard** - Overview and quick actions
2. **Purchase** - Raw material management
3. **Processing** - Stage-wise workflow board
4. **Payments** - Worker payment management
5. **Receipts** - Customer receipt tracking
6. **Reports** - Profit analysis and insights

## 🚀 **Getting Started**

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 31+
- Kotlin 1.8+

### Installation
1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Run on device or emulator

### Database Setup
The app uses Room database with automatic migration. No manual setup required.

## 💼 **Business Logic**

### Profit Calculation Formula
```
Raw Cost = metersConsumed × ratePerMeter
Stage Costs = sum(processing_records.totalAmount)
Total Cost = Raw Cost + Stage Costs
Finished Sets = setsCreated - totalLossSets
Cost per Set = Total Cost ÷ Finished Sets
Profit per Set = Sale Price - Cost per Set
Profit % = (Profit per Set ÷ Cost per Set) × 100
```

### Processing Workflow
1. **Purchase** → Raw cloth batches
2. **Template** → Define set specifications
3. **Create Sets** → Allocate meters from batches
4. **Sutarang** → First processing stage
5. **Bandhai** → Second processing stage
6. **Coloring** → Final processing stage
7. **Loss Entry** → Record any losses
8. **Sales** → Sell finished sets
9. **Receipts** → Track payments received

## 🔧 **Development**

### Project Structure
```
app/src/main/java/com/hamid/satindress/
├── data/
│   ├── entities/          # Room entities
│   ├── dao/              # Data access objects
│   ├── AppDatabase.kt    # Database configuration
│   ├── DataRepository.kt # Repository pattern
│   └── ProfitCalculator.kt # Business logic
├── ui/
│   ├── screens/          # Compose screens
│   ├── viewmodel/        # ViewModels
│   └── theme/           # Material3 theming
├── di/                  # Dependency injection
└── MainActivity.kt      # Entry point
```

### Key Technologies
- **Room**: Local database with Flow support
- **Hilt**: Dependency injection
- **Compose**: Modern UI toolkit
- **Material3**: Latest design system
- **StateFlow**: Reactive state management

## 📊 **Data Model**

### Core Entities
- **ClothBatch**: Raw material purchases
- **SetTemplate**: Reusable set specifications
- **CreatedSet**: Sets created from batches
- **ProcessingRecord**: Stage-wise processing
- **LossRecord**: Loss tracking
- **Sale**: Sales transactions
- **Payment**: Worker payments
- **Receipt**: Customer receipts

## 🔒 **Security & Privacy**

- All data stored locally on device
- No cloud synchronization
- Export functionality for data portability
- Git backup for code versioning

## 📈 **Performance**

- Optimized database queries
- Lazy loading for large datasets
- Efficient state management
- Minimal memory footprint

## 🐛 **Troubleshooting**

### Common Issues
1. **Database errors**: Check Room version compatibility
2. **UI not updating**: Verify StateFlow collection
3. **Navigation issues**: Check Hilt injection

### Debug Tools
- Database Inspector in Android Studio
- Layout Inspector for UI debugging
- Logcat for runtime issues

## 🤝 **Contributing**

1. Fork the repository
2. Create feature branch
3. Commit changes
4. Push to branch
5. Create Pull Request

## 📄 **License**

This project is licensed under the MIT License - see the LICENSE file for details.

## 📞 **Support**

For support and questions:
- Create an issue in the repository
- Check the documentation
- Review the code comments

## 🔄 **Version History**

- **v1.0.0**: Initial release with complete business workflow
- All milestones (M1-M10) implemented
- Full feature set for dress manufacturing business

---

**Built with ❤️ for the dress manufacturing industry**

