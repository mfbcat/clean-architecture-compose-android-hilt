# Multimodule App with Clean Code Layers specification

## 1. Objective

Build a multi module App with JetPack Compose and a Clean Code architecture, separating layers. 

## 2. Requirements

Add navigation in the main module app. Use modules to display each of the four bottom menu items.
Leave Home, Claims and Profile empty. For demo purposes build a simple Policies screen as follows.

### 2.1. Screen: "My Policies"

*   **Data Source:** Fetch and display 3 sample policies. The data can be sourced in one of the following ways:
    *   Hardcoded data directly in the code.
    *   JSON data read from a local file bundled with the app.
    *   Data from a mocked API endpoint (local or remote).

*   **Policy Card Display:** Each policy should be represented as a card with the following information:

    *   **Policy Name:**  The name of the insurance policy.
    *   **Policy Number:** The unique identifier for the policy.
    *   **Policy Status:**  The current status of the policy (e.g., "Active", "Lapsed").
    *   **Next Premium Due:**  The date the next premium payment is due.

*   **"Read More" Button:**  Each policy card should include a "Read More" button. When pressed, it expands the card to reveal additional policy details:

    *   **Start Date:** The date the policy coverage began.
    *   **Maturity Date:** The date the policy coverage ends.
    *   **Sum Assured:** The total amount of coverage provided by the policy.
    *   **Premium Frequency:**  How often premiums are paid (e.g., "Monthly", "Annually").
    *   **Last Premium Paid:** The date the last premium payment was made.
    *   **Next Premium Amount:** The amount of the next premium payment.

### 2.2. Header and Footer

*   **Header:** The screen should have a header section that includes:
    *   App name and/or logo.
    *   The screen title "My Policies".

*   **Footer:** The screen should have a bottom navigation bar with the following elements:
    *   Home
    *   Policies
    *   Claims
    *   Profile

    *Note:  Implement actual navigation is not required, the icons are sufficent to be tested.*

## 3. Design

*   **Flexibility:**  The developer is free to use their own design or follow a design reference provided separately (e.g., a Figma file).

*   **Color Theme:** If applying a provided design refer to these colours, if not feel free to create your own.
    *   **Dark Blue:** `#002C5F`
    *   **Light Red:** `#FF6F61`

## 4. Technology Stack

Choose one of the following technology stacks:

*   **iOS:**
    *   Swift / SwiftUI
    *   Swift / UIKit

*   **Android:**
    *   Kotlin / Jetpack Compose
    *   Kotlin / XML

## 5. Bonus Features (Optional)

*   **Expand/Collapse Animation:** Implement an animation when expanding/collapsing the "Read More" section of the policy card.
*   **Reusable Components:** Design the UI using reusable components for better code maintainability.
*   **Organized Folder Structure:** Maintain a clean and well-organized folder structure for the project.
*   **Proper State Management:** Implement a robust state management solution to handle UI updates and data flow efficiently.