# Hold On — Android App (Vote Screen)

## Overview
**Hold On** is a social app where people post personal dilemmas and the community votes on what they should do. There are only three choices: **Stay**, **Wait**, or **Let Go**.

This project implements the **Vote Screen** — the core interaction screen of the app — based on the final design from the P2 Project Design Document.

## Setup Instructions

### Prerequisites
- **Android Studio** (Arctic Fox or later recommended)
- **Java 11** (configured in the project)
- **Android SDK 34** (compileSdk)
- **Minimum SDK 24** (Android 7.0+)

### Opening the Project
1. Unzip the `HoldOn` folder
2. Open Android Studio → **File → Open** → select the `HoldOn` root folder
3. Let Gradle sync complete
4. Run on an emulator or physical device

## Project Structure

```
HoldOn/
├── app/src/main/
│   ├── java/com/holdon/app/
│   │   ├── MainActivity.java            # Main activity with bottom nav
│   │   ├── fragments/
│   │   │   ├── VoteFragment.java         # Core vote screen logic
│   │   │   └── PlaceholderFragment.java  # Stub for other tabs
│   │   ├── models/
│   │   │   └── Dilemma.java              # Data model
│   │   └── utils/
│   │       └── DonutChartView.java       # Custom donut chart view
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_main.xml         # Main layout with BottomNav
│   │   │   └── fragment_vote.xml         # Vote screen layout
│   │   ├── drawable/                     # Backgrounds, shapes
│   │   ├── menu/bottom_nav_menu.xml      # Navigation menu
│   │   ├── values/
│   │   │   ├── colors.xml                # Warm theme colors
│   │   │   ├── strings.xml               # All string resources
│   │   │   ├── themes.xml                # Material theme
│   │   │   └── dimens.xml                # Dimension constants
│   │   └── color/
│   │       └── bottom_nav_color.xml      # Nav item color selector
│   └── AndroidManifest.xml
├── build.gradle                          # Project-level
├── app/build.gradle                      # App-level (Java 11)
├── settings.gradle
└── gradle.properties
```

## Features Implemented

### Vote Screen (Before Voting)
- Header with app name "hold on", online indicator, notification bell
- Action row: Skip, Save, Report buttons
- Dilemma card with: anonymous author, italic serif text in quotation marks, topic tags, vote count, countdown timer
- Three circular vote buttons with icons and subtitles:
  - 🌱 **Stay** — "hold on tight" (green)
  - ⏳ **Wait** — "let it settle" (amber)
  - 🕊️ **Let Go** — "set it free" (soft red)

### Vote Screen (After Voting)
- Pulse animation on selected button
- Smooth transition from voting area to results
- Custom donut chart showing vote distribution
- Color-coded legend with percentages
- Confirmation text: "you and X% chose [option]"
- "→ next dilemma" button

### Animations
- Card slide-in on load
- Staggered overshoot entrance for vote buttons
- Pulse effect when voting
- Fade/slide transitions between vote and results
- Skip slides the card out to the left

### Navigation
- Bottom navigation: Feed, Explore, Post (center), Vote, Profile
- Vote tab selected by default
- Other tabs show placeholder screens

## Sample Dilemmas
The app ships with 5 hardcoded dilemmas for testing. In a production version, these would come from a backend API.

## Design Decisions (from PDF)
- **Warm light theme** chosen over dark (both test users preferred it)
- **Circular vote buttons** with icons (merged feedback from both prototypes)
- **Results hidden until after voting** (prevent crowd influence)
- **Donut chart only** — bar graphs removed (test user said they were redundant)
- **Skip/Save/Report above the card** (compromise position from user feedback)
- **Subtitles under options** ("hold on tight", etc.) for emotional weight
- **"Next dilemma" button** instead of auto-advance (user wanted time to reflect)
